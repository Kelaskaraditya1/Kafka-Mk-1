package com.starkindustries.producer.controller;

import com.starkindustries.producer.keys.Keys;
import com.starkindustries.producer.model.Rider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.util.MimeTypeUtils;


import java.time.Instant;
import java.util.*;
import java.util.function.Supplier;

//@RestController
//@RequestMapping("/producer")
@Slf4j
@Configuration
public class ProducerController {

//    @Autowired
//    public KafkaTemplate<String,Rider> kafkaTemplate;
//
//    @PostMapping("/send")
//    public ResponseEntity<?> sendMessage(@RequestParam("message") String message){
//
//        Map<String, Object> response = new HashMap<>();
//
//        response.put(Keys.TIME_STAMP, Instant.now());
//
//        if(message!=null && !message.isEmpty()){
//
//            Rider rider = Rider.builder()
//                    .riderId(UUID.randomUUID().toString())
//                    .latitude( 11.25)
//                    .longitude( 22.69)
//                    .build();
//
//            var messageResponse = this.kafkaTemplate.send(Keys.TOPIC_NAME,rider);
//            if(messageResponse!=null){
//                response.put(Keys.STATUS, HttpStatus.OK);
//                response.put(Keys.STATUS_CODE,HttpStatus.OK.value());
//                response.put(Keys.MESSAGE,"Message sent successfully!!");
//                response.put(Keys.BODY,rider);
//
//                return ResponseEntity.status(HttpStatus.OK).body(response);
//            }else{
//                response.put(Keys.STATUS, HttpStatus.INTERNAL_SERVER_ERROR);
//                response.put(Keys.STATUS_CODE,HttpStatus.INTERNAL_SERVER_ERROR.value());
//                response.put(Keys.MESSAGE,"Failed to send message!!");
//
//                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//            }
//        }else{
//
//            response.put(Keys.STATUS, HttpStatus.INTERNAL_SERVER_ERROR);
//            response.put(Keys.STATUS_CODE,HttpStatus.INTERNAL_SERVER_ERROR.value());
//            response.put(Keys.MESSAGE,"Enter proper message!!");
//
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//
//        }
//
//    }

    @Bean
    public Supplier<Rider> getRiderLocation(){

        return ()->{

            Rider rider = Rider.builder()
                    .riderId(UUID.randomUUID().toString())
                    .latitude(22.64)
                    .longitude(10.85)
                    .build();
            log.info("Rider:{}",rider);
            return rider;
        };

    }

    @Bean
    public Supplier<Message<String>> processRiderStatus(){

        Random random = new Random();
        return ()->{
            String riderId = "riderId"+random.nextInt(20);
            String status = random.nextBoolean()?"Ride Started":"Ride Completed";
            return MessageBuilder.withPayload(riderId+":"+status)
                    .setHeader(KafkaHeaders.KEY,riderId.getBytes())
                    .setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.TEXT_PLAIN)
                    .build();
        };
    }

}
