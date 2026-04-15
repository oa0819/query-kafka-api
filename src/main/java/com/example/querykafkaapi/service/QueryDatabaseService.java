package com.example.querykafkaapi.service;

import com.example.querykafkaapi.entity.QueryResultEntity;
import com.example.querykafkaapi.model.QueryResultResponse;
import com.example.querykafkaapi.repository.QueryResultRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.Optional;

@Service
public class QueryDatabaseService {

    private static final Logger logger = LogManager.getLogger(QueryDatabaseService.class);
    private final QueryResultRepository queryResultRepository;

    public QueryDatabaseService(QueryResultRepository queryResultRepository) {
        this.queryResultRepository = queryResultRepository;
    }

    @Async
    public CompletableFuture<Void> createQueuedResult(String queryId, String question) {
        try {
            logger.debug("Creating queued result record for queryId={}", queryId);
            QueryResultEntity queryResultEntity = new QueryResultEntity(queryId, question, null, "QUEUED");
            queryResultRepository.save(queryResultEntity);
            logger.info("Queued result record saved for queryId={}", queryId);
            return CompletableFuture.completedFuture(null);
        } catch (Exception exception) {
            logger.error("Failed to create queued result for queryId={}", queryId, exception);
            return CompletableFuture.failedFuture(new IllegalStateException("Failed to create queued DB record", exception));
        }
    }

    @Async
    public CompletableFuture<Void> updateProcessedResult(String queryId, String question, String result) {
        try {
            logger.debug("Updating processed result for queryId={}", queryId);
            QueryResultEntity queryResultEntity = queryResultRepository.findById(queryId)
                    .orElseGet(QueryResultEntity::new);

            queryResultEntity.setQueryId(queryId);
            queryResultEntity.setQuestion(question);
            queryResultEntity.setResult(result);
            queryResultEntity.setStatus("COMPLETED");

            queryResultRepository.save(queryResultEntity);
            logger.info("Processed result saved for queryId={}", queryId);
            return CompletableFuture.completedFuture(null);
        } catch (Exception exception) {
            logger.error("Failed to update processed result for queryId={}", queryId, exception);
            return CompletableFuture.failedFuture(new IllegalStateException("Failed to update processed DB record", exception));
        }
    }

    public Optional<QueryResultResponse> findById(String queryId) {
        try {
            logger.debug("Fetching result from database for queryId={}", queryId);
            return queryResultRepository.findById(queryId)
                    .map(entity -> new QueryResultResponse(
                            entity.getQueryId(),
                            entity.getQuestion(),
                            entity.getResult(),
                            entity.getStatus()
                    ));
        } catch (Exception exception) {
            logger.error("Failed to fetch result for queryId={}", queryId, exception);
            throw new IllegalStateException("Failed to fetch query result from DB", exception);
        }
    }
}
