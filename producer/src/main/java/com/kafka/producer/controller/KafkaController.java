package com.kafka.producer.controller;

import com.kafka.producer.service.KafkaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class KafkaController {

    private final KafkaService kafkaService;

    public KafkaController(KafkaService kafkaService) {
        this.kafkaService = kafkaService;
    }


    @PostMapping("/send")
    public String sendMessage(@RequestParam("msg") String message) {
    return kafkaService.sendMessage(message);
    }
}
