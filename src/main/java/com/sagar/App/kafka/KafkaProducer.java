package com.sagar.App.kafka;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private static final Logger log =  LoggerFactory.getLogger(KafkaProducer.class);


    private KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String topic, String message){
        log.info("Sending Message: {}, to topic {}", message,topic);
        kafkaTemplate.send(topic, message);
    }
}
