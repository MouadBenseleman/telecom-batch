package com.example.telecom_batch.controller;

import com.example.telecom_batch.batch.service.BatchService;
import com.example.telecom_batch.entity.TelecomCall;
import com.example.telecom_batch.repository.TelecomCallRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calls")
@RequiredArgsConstructor
public class CallController {

    private final TelecomCallRepository repository;

    private final BatchService batchService;

    @GetMapping
    public Iterable<TelecomCall> getAll() {
        return repository.findAll();
    }

    @PostMapping("/run")
    public ResponseEntity<String> runJob() {
        try {
            batchService.runJob();
            return ResponseEntity.ok("Job lancé avec succès");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erreur : " + e.getMessage());
        }
    }

    @GetMapping("/count")
    public ResponseEntity<?> count() {
        return ResponseEntity.ok("Total : " + repository.count());
    }
}
