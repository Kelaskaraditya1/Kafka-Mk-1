package com.starkindustries.producer.topics;

import com.starkindustries.producer.keys.Keys;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopics {
    @Bean
    public NewTopic createKafkaTopic(){
        return new NewTopic(Keys.TOPIC_NAME,3,(short)1);
    }
}
