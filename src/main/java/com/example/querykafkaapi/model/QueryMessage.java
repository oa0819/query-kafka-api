package com.example.querykafkaapi.model;

public class QueryMessage {

    private String queryId;
    private String question;

    public QueryMessage() {
    }

    public QueryMessage(String queryId, String question) {
        this.queryId = queryId;
        this.question = question;
    }

    public String getQueryId() {
        return queryId;
    }

    public void setQueryId(String queryId) {
        this.queryId = queryId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}
