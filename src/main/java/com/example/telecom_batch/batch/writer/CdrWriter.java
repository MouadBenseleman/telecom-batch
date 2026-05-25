package com.example.telecom_batch.batch.writer;

import com.example.telecom_batch.entity.TelecomCall;
import com.example.telecom_batch.repository.TelecomCallRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CdrWriter {
    private final TelecomCallRepository repository;

    @Bean
    public ItemWriter<TelecomCall> writer() {
        return items -> repository.saveAll(items);
    }
}
