package com.example.querykafkaapi.service;

import com.example.querykafkaapi.model.QueryMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class QueryProducerService {

    private static final Logger logger = LogManager.getLogger(QueryProducerService.class);
    private final KafkaTemplate<String, QueryMessage> kafkaTemplate;
    private final String queryTopic;
    private final QueryDatabaseService queryDatabaseService;

    public QueryProducerService(
            KafkaTemplate<String, QueryMessage> kafkaTemplate,
            @Value("${app.kafka.query-topic}") String queryTopic,
            QueryDatabaseService queryDatabaseService
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.queryTopic = queryTopic;
        this.queryDatabaseService = queryDatabaseService;
    }

    public void publishQuestion(QueryMessage queryMessage) {
        try {
            logger.info("Publishing question for queryId={} to topic={}", queryMessage.getQueryId(), queryTopic);
            logger.debug("Creating queued DB record for queryId={}", queryMessage.getQueryId());
            queryDatabaseService.createQueuedResult(queryMessage.getQueryId(), queryMessage.getQuestion())
                    .exceptionally(exception -> {
                        logger.error("Async DB create failed for queryId={}", queryMessage.getQueryId(), exception);
                        return null;
                    });
            kafkaTemplate.send(queryTopic, queryMessage.getQueryId(), queryMessage);
            logger.info("Kafka publish and async DB create triggered for queryId={}", queryMessage.getQueryId());
        } catch (Exception exception) {
            logger.error("Failed to publish Kafka message for queryId={}", queryMessage.getQueryId(), exception);
            throw new IllegalStateException("Failed to publish question to Kafka", exception);
        }
    }
}
