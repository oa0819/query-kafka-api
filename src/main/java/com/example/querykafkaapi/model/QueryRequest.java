package com.example.querykafkaapi.model;

import jakarta.validation.constraints.NotBlank;

public class QueryRequest {

    @NotBlank(message = "question is required")
    private String question;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}
