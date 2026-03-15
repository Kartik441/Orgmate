package com.ai_project.orgmate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.ai_project.orgmate.dto.ExpenseClaim;
import com.ai_project.orgmate.service.ExpenseClaimService;

@RestController
@RequestMapping("/employees/{employeeId}/expense-claims")
public class ExpenseClaimController {

    private final ExpenseClaimService expenseClaimService;

    public ExpenseClaimController(ExpenseClaimService expenseClaimService) {
        this.expenseClaimService = expenseClaimService;
    }

    @GetMapping
    public List<ExpenseClaim> getExpenseClaims(
            @PathVariable Long employeeId,
            @RequestParam(required = false) String status) {

        if (status != null && !status.isBlank()) {
            return expenseClaimService.getExpenseClaimsByStatus(employeeId, status);
        }
        return expenseClaimService.getExpenseClaims(employeeId);
    }
}