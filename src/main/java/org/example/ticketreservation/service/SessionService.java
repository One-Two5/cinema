package org.example.ticketreservation.service;

import org.example.ticketreservation.dto.SessionResponse;
import org.example.ticketreservation.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public List<SessionResponse> getUpcomingSessions() {
        return sessionRepository.findUpcomingSessions();
    }
}
