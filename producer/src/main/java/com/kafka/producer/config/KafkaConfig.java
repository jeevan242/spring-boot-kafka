package com.kafka.producer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic createMyTopic() {
        return new NewTopic("my-topic-bean-2", 2, (short) 1);
    }

    @Bean
    public NewTopic createRiderTopic() {
        return new NewTopic("rider-model-topic", 2, (short) 1);
    }
}
