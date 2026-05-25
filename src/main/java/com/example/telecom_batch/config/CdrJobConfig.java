package com.example.telecom_batch.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CdrJobConfig {

    @Bean
    public Job job(JobRepository jobRepository, Step step) {

        return new JobBuilder("cdr-job", jobRepository)
                .start(step)
                .build();
    }
}
