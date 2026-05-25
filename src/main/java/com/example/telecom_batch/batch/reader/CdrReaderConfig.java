package com.example.telecom_batch.batch.reader;

import com.example.telecom_batch.entity.TelecomCall;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.LineMapper;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.ConversionService;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.core.io.ClassPathResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Configuration
public class CdrReaderConfig {

    @Bean
    public FlatFileItemReader<TelecomCall> reader() {
        return new FlatFileItemReaderBuilder<TelecomCall>()
                .name("cdrReader")
                .resource(new ClassPathResource("cdr-data.csv"))
                .delimited()
                .names("caller", "receiver", "callDate", "duration", "cost", "type", "city")
                .linesToSkip(1)
                .fieldSetMapper(fieldSetMapper())  // ← mapper personnalisé
                .build();
    }

    private BeanWrapperFieldSetMapper<TelecomCall> fieldSetMapper() {
        BeanWrapperFieldSetMapper<TelecomCall> mapper = new BeanWrapperFieldSetMapper<>();
        mapper.setTargetType(TelecomCall.class);
        mapper.setConversionService(conversionService()); // ← enregistrer le converter
        return mapper;
    }

    private ConversionService conversionService() {
        DefaultConversionService service = new DefaultConversionService();
        DefaultConversionService.addDefaultConverters(service);

        // Converter String → LocalDateTime
        service.addConverter(String.class, LocalDateTime.class, source ->
                LocalDateTime.parse(source, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        );

        return service;
    }
}
