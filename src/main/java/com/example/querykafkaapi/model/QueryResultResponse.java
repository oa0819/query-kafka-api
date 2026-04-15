package com.example.querykafkaapi.model;

public class QueryResultResponse {

    private String queryId;
    private String question;
    private String result;
    private String status;

    public QueryResultResponse() {
    }

    public QueryResultResponse(String queryId, String question, String result, String status) {
        this.queryId = queryId;
        this.question = question;
        this.result = result;
        this.status = status;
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

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
