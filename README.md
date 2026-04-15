````md
# Query Kafka API (Spring Boot)

This project exposes a REST API that:

1. receives user queries,
2. publishes them to a Kafka topic,
3. consumes messages from Kafka,
4. processes and persists the results,
5. retrieves results using a query ID.

## Prerequisites
- Docker Desktop installed and running

## Running the Application

1. Start all required services:
```bash
docker compose up -d
````

2. Access Cloud DBeaver at:
   http://localhost:8978

3. Click Next, enter any username and password for administrator credentials, then click Next and Finish.

4. You will be redirected to the login page, enter your credentials.

5. In the top-right corner, click the Settings icon and select Back to App.

6. Create a new database connection:

   * Choose PostgreSQL driver
   * Host: "postgres"
   * Enter DB username="postgres" and password="postgres"
   * Keep all other values as it is

7. Click Test Connection, then Create.

8. Inside the postgres database within the created connection, locate the `query_results` table.

9. Start a Kafka consumer in the terminal to monitor messages:

```bash
docker exec -it kafka kafka-console-consumer \
  --topic user-query-topic \
  --bootstrap-server kafka:9092 \
  --from-beginning
```

10. Publish a query using the API:

```bash
curl --location 'http://localhost:8080/api/queries' \
--header 'Content-Type: application/json' \
--data '{
  "question": "what is 2+2"
}'
```

11. Verify the new entry and result in the `query_results` table.

12. Check the terminal to confirm the Kafka message was consumed.

13. Fetch a specific query result:

```bash
curl --location 'http://localhost:8080/api/queries/{query_id}'
```
