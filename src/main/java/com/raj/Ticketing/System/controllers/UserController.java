package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.dto.CommentResponseDTO;
import com.raj.Ticketing.System.dto.TicketResponseDTO;
import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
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
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final TicketService ticketService;
    private final CommentsService commentService;

    @PreAuthorize("hasRole('USER')")
    @PostMapping("/tickets")
    public ResponseEntity<TicketResponseDTO> createTicket(@RequestBody Ticket ticket, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        Ticket createdTicket = ticketService.createTicket(ticket, user);
        return ResponseEntity.ok(EntityMapper.toTicketDTO(createdTicket));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/tickets")
    public ResponseEntity<List<TicketResponseDTO>> getMyTickets(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        List<TicketResponseDTO> tickets = ticketService.getTicketsByUser(user)
                .stream()
                .map(EntityMapper::toTicketDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(tickets);
    }

    @PreAuthorize("hasRole('USER')")
    @PostMapping("/tickets/{ticketId}/comments")
    public ResponseEntity<CommentResponseDTO> addComment(
            @PathVariable Long ticketId,
            @RequestBody    String comment,
            Authentication authentication
    ) {
        String email = authentication.getName();
        User user = userService.getUserByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        Comment savedComment = commentService.addComment(ticketId, user, comment);
        return ResponseEntity.ok(EntityMapper.toCommentDTO(savedComment));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/tickets/{ticketId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> getComments(@PathVariable Long ticketId) {
        List<CommentResponseDTO> comments = commentService.getCommentsByTicket(ticketId)
                .stream()
                .map(EntityMapper::toCommentDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(comments);
    }
}
