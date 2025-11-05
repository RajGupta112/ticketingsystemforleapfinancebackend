package com.raj.Ticketing.System.dto;

import java.time.LocalDateTime;

public record CommentResponseDTO(
        Long id,
        String content,
        String authorEmail,
        LocalDateTime createdAt
) {}
