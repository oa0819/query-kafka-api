package com.example.querykafkaapi.service;

import com.example.querykafkaapi.entity.QueryResultEntity;
import com.example.querykafkaapi.model.QueryResultResponse;
import com.example.querykafkaapi.repository.QueryResultRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class QueryResultStore {

    private static final Logger logger = LogManager.getLogger(QueryResultStore.class);
    private final QueryResultRepository queryResultRepository;

    public QueryResultStore(QueryResultRepository queryResultRepository) {
        this.queryResultRepository = queryResultRepository;
    }

    public void save(QueryResultResponse queryResultResponse) {
        try {
            logger.debug("Saving query result through store for queryId={}", queryResultResponse.getQueryId());
            QueryResultEntity entity = new QueryResultEntity(
                    queryResultResponse.getQueryId(),
                    queryResultResponse.getQuestion(),
                    queryResultResponse.getResult(),
                    queryResultResponse.getStatus()
            );
            queryResultRepository.save(entity);
            logger.info("Query result store saved queryId={}", queryResultResponse.getQueryId());
        } catch (Exception exception) {
            logger.error("Failed to save query result for queryId={}", queryResultResponse.getQueryId(), exception);
            throw new IllegalStateException("Failed to save query result", exception);
        }
    }

    public Optional<QueryResultResponse> findById(String queryId) {
        try {
            logger.debug("Query result store lookup for queryId={}", queryId);
            return queryResultRepository.findById(queryId)
                    .map(entity -> new QueryResultResponse(
                            entity.getQueryId(),
                            entity.getQuestion(),
                            entity.getResult(),
                            entity.getStatus()
                    ));
        } catch (Exception exception) {
            logger.error("Failed query result store lookup for queryId={}", queryId, exception);
            throw new IllegalStateException("Failed to lookup query result", exception);
        }
    }
}
