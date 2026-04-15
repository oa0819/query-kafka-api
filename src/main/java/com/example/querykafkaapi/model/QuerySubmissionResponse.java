package com.example.querykafkaapi.model;

public class QuerySubmissionResponse {

    private String queryId;
    private String status;

    public QuerySubmissionResponse() {
    }

    public QuerySubmissionResponse(String queryId, String status) {
        this.queryId = queryId;
        this.status = status;
    }

    public String getQueryId() {
        return queryId;
    }

    public void setQueryId(String queryId) {
        this.queryId = queryId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
