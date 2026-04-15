package com.example.querykafkaapi.service;

import com.example.querykafkaapi.model.QueryMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class QueryConsumerService {

    private static final Logger logger = LogManager.getLogger(QueryConsumerService.class);
    private final QueryProcessingService queryProcessingService;
    private final QueryDatabaseService queryDatabaseService;

    public QueryConsumerService(QueryProcessingService queryProcessingService, QueryDatabaseService queryDatabaseService) {
        this.queryProcessingService = queryProcessingService;
        this.queryDatabaseService = queryDatabaseService;
    }

    @KafkaListener(topics = "${app.kafka.query-topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeQuestion(QueryMessage queryMessage) {
        try {
            logger.info("Consumed Kafka message for queryId={}", queryMessage.getQueryId());
            logger.debug("Processing question for queryId={} question={}", queryMessage.getQueryId(), queryMessage.getQuestion());
            String result = queryProcessingService.process(queryMessage.getQuestion());
            queryDatabaseService.updateProcessedResult(queryMessage.getQueryId(), queryMessage.getQuestion(), result)
                    .exceptionally(exception -> {
                        logger.error("Async DB update failed for queryId={}", queryMessage.getQueryId(), exception);
                        return null;
                    });
            logger.info("Processed question and triggered async DB update for queryId={}", queryMessage.getQueryId());
        } catch (Exception exception) {
            logger.error("Failed to consume/process message for queryId={}", queryMessage.getQueryId(), exception);
            throw new IllegalStateException("Failed while consuming Kafka message", exception);
        }
    }
}
