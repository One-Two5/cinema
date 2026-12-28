package org.example.ticketreservation.controller;

import org.example.ticketreservation.dto.SessionResponse;
import org.example.ticketreservation.service.SessionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @GetMapping
    public List<SessionResponse> getSessions() {
        return sessionService.getUpcomingSessions();
    }
}
