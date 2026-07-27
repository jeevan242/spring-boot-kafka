package com.kafka.producer.service;

import com.kafka.producer.model.RiderModel;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final KafkaTemplate<String, RiderModel> kafkaTemplateObj;

    public KafkaService(KafkaTemplate<String, String> kafkaTemplate, KafkaTemplate<String, RiderModel> kafkaTemplateObj) {
        this.kafkaTemplate = kafkaTemplate;
        this.kafkaTemplateObj = kafkaTemplateObj;
    }

    public String sendMessage(String message) {
        kafkaTemplate.send("my-topic", message);
        return "Msg sent "+message;
    }


    public String sendMessageObj(RiderModel riderModel) {
        kafkaTemplateObj.send("rider-model-topic", riderModel);
        return "Msg sent "+riderModel.getId();
    }
}
