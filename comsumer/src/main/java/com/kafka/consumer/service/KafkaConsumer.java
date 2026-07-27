package com.kafka.consumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "my-topic", groupId = "my-group-id")
    public void listen(String message){
        System.out.println("Got msg 1 "+message);
    }

    @KafkaListener(topics = "my-topic", groupId = "my-group-id")
    public void listen1(String message){
        System.out.println("Got msg 2 "+message);
    }

    @KafkaListener(topics = "my-topic", groupId = "my-group-id-1")
    public void listen2(String message){
        System.out.println("Got msg from diff group "+message);
    }
}
