package com.starkindustries.consumer.consumer;

import com.starkindustries.consumer.model.Rider;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.kafka.dsl.Kafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Slf4j
@Component
@Configuration
public class KafkaConsumer {

//    private static final Logger log = LoggerFactory.getLogger(KafkaConsumer.class);
//
//    @KafkaListener(topics = "MY_NEW_TOPIC",groupId = "my-group")
//    public void listen1(Rider rider){
//        log.info("Message Received:{}",rider);
//
//    }
//
//    @KafkaListener(topics = "MY_NEW_TOPIC",groupId = "my-group")
//    public void listen2(Rider rider){
//        log.info("Message Received:{}",rider);
//    }

    @Bean
    public Consumer<Rider> processRiderLocation(){
        return rider->{
            log.info("Rider information:{}",rider);
        };
    }


}
