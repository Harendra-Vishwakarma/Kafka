package com.kafka.producer.kafkaproducer.controller;

import com.kafka.producer.kafkaproducer.dto.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/produce-order")
public class ProducerController {

    @Autowired
    private KafkaTemplate<String, OrderRequest> kafkaTemplate;

    @PostMapping
    public ResponseEntity<?> produceOrder(@RequestBody OrderRequest orderRequest){

        kafkaTemplate.send("order-events",orderRequest);

        return ResponseEntity.ok("Message send to kafka successfully");

    }
}
