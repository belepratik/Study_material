package net.javaguides.springbootkafkatutorial.controller;

import net.javaguides.springbootkafkatutorial.kafka.JsonKafkaProducer;
import net.javaguides.springbootkafkatutorial.kafka.KafkaProducers;
import net.javaguides.springbootkafkatutorial.payload.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonMessageController {
    private JsonKafkaProducer kafkaProducers;

    public JsonMessageController(JsonKafkaProducer kafkaProducers) {
        this.kafkaProducers = kafkaProducers;
    }

    @PostMapping("/publish")
    @GetMapping("/publish")
    public ResponseEntity<String> publish(@RequestParam("message") String message){
        kafkaProducers.sendMessage(message);
        return ResponseEntity.ok("Message sent to the topic");
    }
}
