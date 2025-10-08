package com.example.kafka.service;

import com.example.kafka.entity.Event;
import com.example.kafka.model.EventDto;

public interface DocumentService {
    Event save(EventDto eventDto);
}
