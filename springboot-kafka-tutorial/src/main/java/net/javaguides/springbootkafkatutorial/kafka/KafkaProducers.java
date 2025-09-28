package net.javaguides.springbootkafkatutorial.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducers {
    private KafkaTemplate<String,String> KafkaTemplate;

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaProducers.class);

    public KafkaProducers(org.springframework.kafka.core.KafkaTemplate<String, String> kafkaTemplate) {
        KafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message){
        LOGGER.info(String.format("Message sent %s", message));
        KafkaTemplate.send("javaguides",message);
     }
}
