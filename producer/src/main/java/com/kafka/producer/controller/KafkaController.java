package com.kafka.producer.controller;

import com.kafka.producer.model.RiderModel;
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

    @PostMapping("/sendObj")
    public String sendMessageObj() {
        RiderModel riderModel = new RiderModel("rider123", 11.3, 11.6);
        return kafkaService.sendMessageObj(riderModel);
    }
}
