package com.ai_project.orgmate.chat;

import com.ai_project.orgmate.chat.dto.ChatRequest;
import com.ai_project.orgmate.chat.dto.ChatResponse;
import com.ai_project.orgmate.service.AttendanceService;
import com.ai_project.orgmate.service.EmployeeService;
import com.ai_project.orgmate.service.ExpenseClaimService;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final VectorStore policyVectorStore;
    private final ChatClient chatClient;

    private final EmployeeService employeeService;
    private final AttendanceService attendanceService;
    private final ExpenseClaimService expenseClaimService;

    public ChatService(VectorStore policyVectorStore,
            ChatClient chatClient,
            EmployeeService employeeService,
            AttendanceService attendanceService,
            ExpenseClaimService expenseClaimService) {
        this.policyVectorStore = policyVectorStore;
        this.chatClient = chatClient;
        this.employeeService = employeeService;
        this.attendanceService = attendanceService;
        this.expenseClaimService = expenseClaimService;
    }

    public ChatResponse handleChat(ChatRequest request) {
        Long employeeId = request.getEmployeeId();
        String message = request.getMessage();

        QuestionType type = QuestionClassifier.classify(message);

        // 1) RAG: retrieve policy context
        var docs = policyVectorStore.similaritySearch(
                SearchRequest.query(message).withTopK(5));

        List<String> policySnippets = docs.stream()
                .map(org.springframework.ai.document.Document::getContent)
                .toList();

        String policyContext = String.join("\n\n---\n\n", policySnippets);

        // 2) Personal data (from our own backend for now)
        String employeeDataContext = "";
        List<String> toolsUsed = List.of();

        if (type == QuestionType.PERSONAL && employeeId != null) {
            EmployeeContext employeeContext = buildEmployeeContext(employeeId);
            employeeDataContext = formatEmployeeContext(employeeContext);
            // later: replace with MCP tools; for now, we can use logical names:
            toolsUsed = List.of("java:leave_balance", "java:pending_expense_claims");
        }

        // 3) Build prompt
        String promptText = """
                You are an AI assistant for employees of the OrgMate portal.

                You have two types of information:
                1) Company policy context
                2) Employee-specific data

                Use the policy context to explain the rules.
                Use the employee data to give personalized answers when available.
                If something is not covered by the policy context, say you don't know.

                Policy context:
                {policyContext}

                Employee data:
                {employeeDataContext}

                Question:
                {message}
                """;

        PromptTemplate template = new PromptTemplate(promptText);
        Prompt prompt = template.create(Map.of(
                "policyContext", policyContext,
                "employeeDataContext", employeeDataContext,
                "message", message));

        String answer = chatClient.prompt(prompt).call().content();

        return new ChatResponse(answer, policySnippets, toolsUsed);
    }

    private EmployeeContext buildEmployeeContext(Long employeeId) {
        // Ensure employee exists (throws if not)
        employeeService.getEmployee(employeeId);

        EmployeeContext ctx = new EmployeeContext();
        ctx.setEmployeeId(employeeId);

        // Leave balances
        var leaveBalances = employeeService.getLeaveBalances(employeeId);
        ctx.setLeaveBalances(leaveBalances);

        // Pending claims
        var pendingClaims = expenseClaimService.getExpenseClaimsByStatus(employeeId, "PENDING");
        ctx.setPendingClaims(pendingClaims);

        // Optional: recent attendance for current month
        // For simplicity, you can hardcode a month or use YearMonth.now()
        /*
         * YearMonth ym = YearMonth.now();
         * var attendance = attendanceService.getAttendanceByEmployeeAndMonth(
         * employeeId, ym.getYear(), ym.getMonthValue());
         * ctx.setRecentAttendance(attendance);
         */

        return ctx;
    }

    private String formatEmployeeContext(EmployeeContext ctx) {
        StringBuilder sb = new StringBuilder();

        sb.append("Employee ID: ").append(ctx.getEmployeeId()).append("\n");

        if (ctx.getLeaveBalances() != null && !ctx.getLeaveBalances().isEmpty()) {
            sb.append("Leave balance:\n");
            ctx.getLeaveBalances().forEach(lb -> sb.append("- ")
                    .append(lb.getLeaveType()).append(" = ")
                    .append(lb.getRemainingDays()).append(" days\n"));
        }

        if (ctx.getPendingClaims() != null && !ctx.getPendingClaims().isEmpty()) {
            sb.append("Pending expense claims:\n");
            ctx.getPendingClaims().forEach(claim -> sb.append("- ")
                    .append(claim.getClaimType())
                    .append(" : ").append(claim.getAmount())
                    .append(" on ").append(claim.getClaimDate())
                    .append(" (").append(claim.getStatus()).append(")\n"));
        }

        if (ctx.getRecentAttendance() != null && !ctx.getRecentAttendance().isEmpty()) {
            sb.append("Recent attendance records:\n");
            ctx.getRecentAttendance().forEach(a -> sb.append("- ")
                    .append(a.getAttendanceDate())
                    .append(" : in=").append(a.getCheckInTime())
                    .append(", out=").append(a.getCheckOutTime())
                    .append("\n"));
        }

        return sb.toString();
    }

}
