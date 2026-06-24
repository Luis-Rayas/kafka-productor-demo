package com.luises.kafka_productor.controller;

import com.luises.kafka_productor.Producer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleRestController {
    private static final Logger log = LoggerFactory.getLogger(SimpleRestController.class);
    private Producer producerKafka;

    @Autowired
    public SimpleRestController(Producer producerKafka) {
        this.producerKafka = producerKafka;
    }


    @PostMapping("/testPublish")
    public String publishMessage(@RequestParam String topic, @RequestParam String message) {
        log.info("Inside the controller");
        producerKafka.sendMessage(topic, message);
        return "Message sent to topic " + topic;
    }
}
