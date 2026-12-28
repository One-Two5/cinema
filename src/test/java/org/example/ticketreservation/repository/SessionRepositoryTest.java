package org.example.ticketreservation.repository;

import org.example.ticketreservation.dto.SessionResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Testcontainers
@Transactional
@Sql("/sql/test-sessions.sql")
public class SessionRepositoryTest {

    @Container
    @ServiceConnection
    private static final PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16");

    @Autowired
    private SessionRepository sessionRepository;

    @Test
    void shouldReturnOnlyUpcomingSessions() {
        List<SessionResponse> actual = sessionRepository.findUpcomingSessions();
        assertEquals(1, actual.size());
        assertEquals(UUID.fromString("33333333-1111-4111-8111-111111111113"), actual.get(0).sessionId());
    }
}
