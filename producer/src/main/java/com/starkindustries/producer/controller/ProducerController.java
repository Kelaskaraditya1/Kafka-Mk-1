package com.starkindustries.producer.controller;

import com.starkindustries.producer.keys.Keys;
import com.starkindustries.producer.model.Rider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    @Autowired
    public KafkaTemplate<String,Rider> kafkaTemplate;

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@RequestParam("message") String message){

        Map<String, Object> response = new HashMap<>();

        response.put(Keys.TIME_STAMP, Instant.now());

        if(message!=null && !message.isEmpty()){

            Rider rider = Rider.builder()
                    .riderId(UUID.randomUUID().toString())
                    .latitude( 11.25)
                    .longitude( 22.69)
                    .build();

            var messageResponse = this.kafkaTemplate.send(Keys.TOPIC_NAME,rider);
            if(messageResponse!=null){
                response.put(Keys.STATUS, HttpStatus.OK);
                response.put(Keys.STATUS_CODE,HttpStatus.OK.value());
                response.put(Keys.MESSAGE,"Message sent successfully!!");
                response.put(Keys.BODY,rider);

                return ResponseEntity.status(HttpStatus.OK).body(response);
            }else{
                response.put(Keys.STATUS, HttpStatus.INTERNAL_SERVER_ERROR);
                response.put(Keys.STATUS_CODE,HttpStatus.INTERNAL_SERVER_ERROR.value());
                response.put(Keys.MESSAGE,"Failed to send message!!");

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        }else{

            response.put(Keys.STATUS, HttpStatus.INTERNAL_SERVER_ERROR);
            response.put(Keys.STATUS_CODE,HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.put(Keys.MESSAGE,"Enter proper message!!");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

        }

    }

}
