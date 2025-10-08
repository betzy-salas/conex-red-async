package com.example.kafka.model;

import lombok.*;

import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EventDto {
    private UUID eventId;
    private LocalDate recordingDate;
    private String recordingUser;
    private Map<String, Object> payload;
}
