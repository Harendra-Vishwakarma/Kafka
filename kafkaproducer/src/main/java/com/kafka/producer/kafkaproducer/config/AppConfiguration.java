package com.kafka.producer.kafkaproducer.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.internals.Topic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class AppConfiguration {

    @Bean
    public NewTopic newTopic(){
        return TopicBuilder.name("order-events").build();
    }
}
