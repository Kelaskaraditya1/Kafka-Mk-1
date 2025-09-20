package com.starkindustries.consumer.consumer;

import com.starkindustries.consumer.model.Rider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(topics = "MY_NEW_TOPIC",groupId = "my-group")
    public void listen1(Rider rider){
        log.info("Message Received:{}",rider);

    }

    @KafkaListener(topics = "MY_NEW_TOPIC",groupId = "my-group")
    public void listen2(Rider rider){
        log.info("Message Received:{}",rider);
    }
}
