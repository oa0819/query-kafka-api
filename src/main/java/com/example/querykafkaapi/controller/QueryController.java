package com.example.querykafkaapi.controller;

import com.example.querykafkaapi.model.QueryMessage;
import com.example.querykafkaapi.model.QueryRequest;
import com.example.querykafkaapi.model.QueryResultResponse;
import com.example.querykafkaapi.model.QuerySubmissionResponse;
import com.example.querykafkaapi.service.QueryDatabaseService;
import com.example.querykafkaapi.service.QueryProducerService;
import jakarta.validation.Valid;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/queries")
public class QueryController {

    private static final Logger logger = LogManager.getLogger(QueryController.class);
    private final QueryProducerService queryProducerService;
    private final QueryDatabaseService queryDatabaseService;

    public QueryController(QueryProducerService queryProducerService, QueryDatabaseService queryDatabaseService) {
        this.queryProducerService = queryProducerService;
        this.queryDatabaseService = queryDatabaseService;
    }

    @PostMapping
    public ResponseEntity<QuerySubmissionResponse> submitQuery(@Valid @RequestBody QueryRequest request) {
        String queryId = UUID.randomUUID().toString();
        try {
            logger.info("Received query submission request, generated queryId={}", queryId);
            logger.debug("Submitting question to producer for queryId={} question={}", queryId, request.getQuestion());
            queryProducerService.publishQuestion(new QueryMessage(queryId, request.getQuestion()));
            logger.info("Query queued successfully for queryId={}", queryId);
            return ResponseEntity
                    .status(HttpStatus.ACCEPTED)
                    .body(new QuerySubmissionResponse(queryId, "QUEUED"));
        } catch (Exception exception) {
            logger.error("Failed to submit query for queryId={}", queryId, exception);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new QuerySubmissionResponse(queryId, "FAILED"));
        }
    }

    @GetMapping("/{queryId}")
    public ResponseEntity<QueryResultResponse> getResult(@PathVariable String queryId) {
        try {
            logger.info("Received result fetch request for queryId={}", queryId);
            return queryDatabaseService.findById(queryId)
                    .map(result -> {
                        logger.info("Query result found for queryId={} status={}", queryId, result.getStatus());
                        return ResponseEntity.ok(result);
                    })
                    .orElseGet(() -> {
                        logger.warn("Query result not found or in progress for queryId={}", queryId);
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                                new QueryResultResponse(queryId, null, null, "NOT_FOUND_OR_IN_PROGRESS")
                        );
                    });
        } catch (Exception exception) {
            logger.error("Failed to fetch query result for queryId={}", queryId, exception);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new QueryResultResponse(queryId, null, null, "FAILED_TO_FETCH_RESULT")
            );
        }
    }
}
