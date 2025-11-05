package com.raj.Ticketing.System.mapper;

import com.raj.Ticketing.System.dto.CommentResponseDTO;
import com.raj.Ticketing.System.dto.TicketResponseDTO;
import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;

public class EntityMapper {

    public static TicketResponseDTO toTicketDTO(Ticket ticket) {
        return new TicketResponseDTO(
                ticket.getId(),
                ticket.getSubject(),
                ticket.getDescription(),
                ticket.getStatus(),
                ticket.getPriority(),
                ticket.getCreatedAt(),
                ticket.getUpdatedAt(),
                ticket.getCreatedBy() != null ? ticket.getCreatedBy().getEmail() : null,
                ticket.getAssignedTo() != null ? ticket.getAssignedTo().getEmail() : null
        );
    }

    public static CommentResponseDTO toCommentDTO(Comment comment) {
        return new CommentResponseDTO(
                comment.getId(),
                comment.getMessage(),
                comment.getUser() != null ? comment.getUser().getEmail() : null,
                comment.getCreatedAt()
        );
    }
}
