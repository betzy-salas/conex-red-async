package com.example.kafka.listener;

import com.example.kafka.service.KafkaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaListenerService {

    private final KafkaService kafkaService;

    @KafkaListener(topics = "${kafka.consumer.topic}", groupId = "${kafka.consumer.groupId}",
            properties = { "spring.json.value.default.type=com.example.kafka.model.EventDto" })
    public void processMessage(String message) {
        log.info("Start - Listener for topic payment-events");
        kafkaService.processMessage(message);
        log.info("End - Listener for topic payment-events");
    }

}
