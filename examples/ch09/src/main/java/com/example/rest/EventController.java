package com.example.rest;

import java.time.Instant;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    @GetMapping("/api/events/latest")
    public EventResponse latest() {
        Instant startsAt = Instant.parse("2026-11-24T01:00:00Z");
        return new EventResponse(9007199254740993L, Instant.now(), startsAt);
    }
}
