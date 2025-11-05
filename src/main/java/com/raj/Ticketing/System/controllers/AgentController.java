package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.dto.CommentResponseDTO;
import com.raj.Ticketing.System.dto.TicketResponseDTO;
import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Status;
import com.raj.Ticketing.System.mapper.EntityMapper;
import com.raj.Ticketing.System.services.CommentsService;
import com.raj.Ticketing.System.services.TicketService;
import com.raj.Ticketing.System.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final TicketService ticketService;
    private final UserService userService;
    private final CommentsService commentService;

    @PreAuthorize("hasRole('AGENT')")
    @GetMapping("/tickets")
    public ResponseEntity<List<TicketResponseDTO>> getAssignedTickets(Authentication authentication) {
        String email = authentication.getName();
        User agent = userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("Agent not found"));
        List<TicketResponseDTO> tickets = ticketService.getTicketByAgent(agent)
                .stream()
                .map(EntityMapper::toTicketDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(tickets);
    }

    @PreAuthorize("hasRole('AGENT')")
    @PutMapping("/tickets/{ticketId}/status")
    public ResponseEntity<TicketResponseDTO> updateStatus(
            @PathVariable Long ticketId,
            @RequestParam String status
    ) {
        try {
            Status newStatus = Status.valueOf(status.trim().toUpperCase());
            Ticket updated = ticketService.updateStatus(ticketId, newStatus);
            return ResponseEntity.ok(EntityMapper.toTicketDTO(updated));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status value: " + status);
        }
    }

    @PreAuthorize("hasRole('AGENT')")
    @PostMapping("/tickets/{ticketId}/comments")
    public ResponseEntity<CommentResponseDTO> addAgentComment(
            @PathVariable Long ticketId,
            @RequestBody String comment,
            Authentication authentication
    ) {
        String email = authentication.getName();
        User agent = userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("Agent not found"));
        Comment savedComment = commentService.addComment(ticketId, agent, comment);
        return ResponseEntity.ok(EntityMapper.toCommentDTO(savedComment));
    }

    @PreAuthorize("hasRole('AGENT')")
    @GetMapping("/tickets/{ticketId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> getTicketComments(@PathVariable Long ticketId) {
        List<CommentResponseDTO> comments = commentService.getCommentsByTicket(ticketId)
                .stream()
                .map(EntityMapper::toCommentDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(comments);
    }


}
