package com.ai_project.orgmate.chat.dto;

import java.util.List;

public class ChatResponse {
    private String answer;
    private List<String> policySnippets; // optional: what RAG returned
    private List<String> toolsUsed; // e.g. ["get_leave_balance"]

    public ChatResponse() {
    }

    public ChatResponse(String answer, List<String> policySnippets, List<String> toolsUsed) {
        this.answer = answer;
        this.policySnippets = policySnippets;
        this.toolsUsed = toolsUsed;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<String> getPolicySnippets() {
        return policySnippets;
    }

    public void setPolicySnippets(List<String> policySnippets) {
        this.policySnippets = policySnippets;
    }

    public List<String> getToolsUsed() {
        return toolsUsed;
    }

    public void setToolsUsed(List<String> toolsUsed) {
        this.toolsUsed = toolsUsed;
    }
}
