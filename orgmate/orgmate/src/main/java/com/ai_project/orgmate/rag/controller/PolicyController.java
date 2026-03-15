package com.ai_project.orgmate.rag.controller;

import org.springframework.web.bind.annotation.*;

import com.ai_project.orgmate.rag.PolicyQaService;

@RestController
@RequestMapping("/policy")
public class PolicyController {

    private final PolicyQaService policyQaService;

    public PolicyController(PolicyQaService policyQaService) {
        this.policyQaService = policyQaService;
    }

    public static class PolicyQuestionRequest {
        private String question;

        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }
    }

    public static class PolicyAnswerResponse {
        private String answer;

        public PolicyAnswerResponse(String answer) {
            this.answer = answer;
        }

        public String getAnswer() {
            return answer;
        }
    }

    @PostMapping("/ask")
    public PolicyAnswerResponse ask(@RequestBody PolicyQuestionRequest request) {
        String answer = policyQaService.answerPolicyQuestion(request.getQuestion());
        return new PolicyAnswerResponse(answer);
    }
}
