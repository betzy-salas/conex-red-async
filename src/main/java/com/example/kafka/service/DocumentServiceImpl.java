package com.example.kafka.service;

import com.example.kafka.entity.Event;
import com.example.kafka.model.EventDto;
import com.example.kafka.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class DocumentServiceImpl implements DocumentService{

    private final EventRepository eventRepository;

    @Override
    public Event save(EventDto eventDto) {
        try {
            log.info("eventDto Received: {}", eventDto.toString());
            Event event = mapperEventDtoToEvent(eventDto);
            log.info("Event Saved: {}", event.toString());
            return eventRepository.save(event);
        } catch (Exception exception) {
            log.error("Exception: {}", exception.getMessage());
            throw new RuntimeException(exception.getMessage(), exception.getCause());
        }
    }

    private Event mapperEventDtoToEvent(EventDto eventDto){
        return Event.builder()
                .eventId(eventDto.getEventId())
                .recordingDate(eventDto.getRecordingDate())
                .recordingUser(eventDto.getRecordingUser())
                .payload(eventDto.getPayload())
                .build();
    }
}
