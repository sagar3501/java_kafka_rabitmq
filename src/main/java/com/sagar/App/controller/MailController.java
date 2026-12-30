package com.sagar.App.controller;

import com.sagar.App.Service.RabbitMQProducer;
import com.sagar.App.kafka.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mail")
public class MailController {

    @Autowired
    private RabbitMQProducer rabbitMQProducer;

    @Autowired
    private KafkaProducer kafkaProducer;

    @GetMapping("/accountcreate")
    public ResponseEntity<String> createMail(@RequestParam String message) {
        rabbitMQProducer.sendMessage(message);
        return ResponseEntity.ok("Account Created");
    }

    @GetMapping("/kafka/create")
    public ResponseEntity<String> createKafkaMail(@RequestParam String message) {
        kafkaProducer.send("StudentDb", message);
        return ResponseEntity.ok("Message Sent Successfully...");
    }
}
