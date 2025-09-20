package com.starkindustries.consumer.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "MY_NEW_TOPIC",groupId = "my-group")
    public void listen1(String message){
        log.info("Message Received:{}",message);

    }

    @KafkaListener(topics = "MY_NEW_TOPIC",groupId = "my-group")
    public void listen2(String message){
        log.info("Message Received:{}",message);
    }
}
