package com.example.telecom_batch.repository;

import com.example.telecom_batch.entity.TelecomCall;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelecomCallRepository extends ElasticsearchRepository<TelecomCall, String> {
}
