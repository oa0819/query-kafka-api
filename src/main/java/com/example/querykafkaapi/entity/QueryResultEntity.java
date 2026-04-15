package com.example.querykafkaapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "query_results")
public class QueryResultEntity {

    @Id
    @Column(name = "query_id", nullable = false, updatable = false)
    private String queryId;

    @Column(name = "question")
    private String question;

    @Column(name = "result", length = 5000)
    private String result;

    @Column(name = "status")
    private String status;

    public QueryResultEntity() {
    }

    public QueryResultEntity(String queryId, String question, String result, String status) {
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
