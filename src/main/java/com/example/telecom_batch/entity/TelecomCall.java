package com.example.telecom_batch.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

import java.time.LocalDateTime;

@Document(indexName = "telecom-calls", createIndex = false)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelecomCall {

    @Id
    private String id;

    private String caller;

    private String receiver;

    private LocalDateTime callDate;

    private Integer duration;

    private Double cost;

    private String type;

    private String city;

}
