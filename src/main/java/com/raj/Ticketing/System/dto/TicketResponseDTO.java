package com.raj.Ticketing.System.dto;

import com.raj.Ticketing.System.enums.Priority;
import com.raj.Ticketing.System.enums.Status;

import java.time.LocalDateTime;

public record TicketResponseDTO(
        Long id,
        String subject,
        String description,
        Status status,
        Priority priority,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String createdByEmail,
        String assignedToEmail
) {}
