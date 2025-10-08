package com.example.kafka.service;

import com.example.kafka.model.EventDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaMessageService implements KafkaService {

    private final ObjectMapper objectMapper;

    private final DocumentService documentService;

    @Override
    public void processMessage(String message) {
        try {
            EventDto eventDto = objectMapper.readValue(message, EventDto.class);
            log.info("Message Received and Transform: {}", eventDto.toString());
            documentService.save(eventDto);
        } catch (JsonProcessingException exception) {
            log.error("There are happen an error: {}", exception.getMessage());
            exception.getMessage();
        }
    }

}
