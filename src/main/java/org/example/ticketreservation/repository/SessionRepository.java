package org.example.ticketreservation.repository;


import org.example.ticketreservation.dto.SessionResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public class SessionRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final String FIND_UPCOMING_SESSIONS = """
            SELECT session.id, movie.title, hall.name, session.start_time
            FROM session
            INNER JOIN movie ON session.movie_id = movie.id
            INNER JOIN hall ON session.hall_id = hall.id
            WHERE session.start_time > now()
            ORDER BY session.start_time ASC
            """;
    public SessionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private SessionResponse mapRow(ResultSet rs, int rowNum) throws SQLException {
        UUID sessionId = rs.getObject("id", UUID.class);
        String movieTitle = rs.getString("title");
        String hallName = rs.getString("name");
        LocalDateTime startTime = rs.getObject("start_time", LocalDateTime.class);
        return new SessionResponse(sessionId, movieTitle, hallName, startTime);
    }

    public List<SessionResponse> findUpcomingSessions() {
        return jdbcTemplate.query(FIND_UPCOMING_SESSIONS, this::mapRow);
    }
}
