package com.example.querykafkaapi.repository;

import com.example.querykafkaapi.entity.QueryResultEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QueryResultRepository extends JpaRepository<QueryResultEntity, String> {
}
