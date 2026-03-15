package com.ai_project.orgmate.chat;

public enum QuestionType {
    POLICY_ONLY,
    PERSONAL
}

class QuestionClassifier {

    static QuestionType classify(String message) {
        if (message == null)
            return QuestionType.POLICY_ONLY;

        String m = message.toLowerCase();
        if (m.contains("my ") ||
                m.contains("i have") ||
                m.contains("do i have") ||
                m.contains("balance") ||
                m.contains("pending") ||
                m.contains("left")) {
            return QuestionType.PERSONAL;
        }
        return QuestionType.POLICY_ONLY;
    }
}
