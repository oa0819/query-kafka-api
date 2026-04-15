package com.example.querykafkaapi.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class QueryProcessingService {

    private static final Logger logger = LogManager.getLogger(QueryProcessingService.class);

    public String process(String question) {
        try {
            logger.debug("Starting query processing for question={}", question);
            String response = "Processed answer for: " + question;
            logger.debug("Finished query processing");
            return response;
        } catch (Exception exception) {
            logger.error("Failed to process query question={}", question, exception);
            throw new IllegalStateException("Failed to process query", exception);
        }
    }
}
