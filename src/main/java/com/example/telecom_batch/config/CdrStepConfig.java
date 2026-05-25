package com.example.telecom_batch.config;

import com.example.telecom_batch.entity.TelecomCall;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.ChunkOrientedStepBuilder;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class CdrStepConfig {

    @Bean
    public Step cdrStep(JobRepository jobRepository,
                        ItemReader<TelecomCall> reader,
                        ItemProcessor<TelecomCall, TelecomCall> processor,
                        ItemWriter<TelecomCall> writer) {

        return new ChunkOrientedStepBuilder<TelecomCall, TelecomCall>("cdr-step", jobRepository, 10)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }
}
