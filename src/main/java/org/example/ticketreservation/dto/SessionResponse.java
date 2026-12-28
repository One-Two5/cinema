package org.example.ticketreservation.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record SessionResponse(UUID sessionId,
                              String movieTitle,
                              String hallName,
                              LocalDateTime startTime) {
}
