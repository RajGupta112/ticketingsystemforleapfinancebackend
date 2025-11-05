package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.dto.TicketResponse;
import com.raj.Ticketing.System.dto.UserResponse;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Status;
import com.raj.Ticketing.System.services.TicketService;
import com.raj.Ticketing.System.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final TicketService ticketService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers().stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getUserName(),
                        user.getEmail(),
                        user.getRole()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/tickets")
    public ResponseEntity<List<TicketResponse>> getAllTickets() {
        List<TicketResponse> tickets = ticketService.getAllTickets().stream()
                .map(ticket -> new TicketResponse(
                        ticket.getId(),
                        ticket.getSubject(),
                        ticket.getDescription(),
                        ticket.getStatus(),
                        ticket.getPriority(),
                        ticket.getCreatedAt(),
                        ticket.getUpdatedAt(),
                        ticket.getCreatedBy() != null ? ticket.getCreatedBy().getUserName() : null,
                        ticket.getAssignedTo() != null ? ticket.getAssignedTo().getUserName() : null
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(tickets);
    }

    @GetMapping("/ticket/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable Long id) {
        return ticketService.GetTicketById(id)
                .map(ticket -> new TicketResponse(
                        ticket.getId(),
                        ticket.getSubject(),
                        ticket.getDescription(),
                        ticket.getStatus(),
                        ticket.getPriority(),
                        ticket.getCreatedAt(),
                        ticket.getUpdatedAt(),
                        ticket.getCreatedBy() != null ? ticket.getCreatedBy().getUserName() : null,
                        ticket.getAssignedTo() != null ? ticket.getAssignedTo().getUserName() : null
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/ticket/{ticketId}/assign/{agentId}")
    public ResponseEntity<?> assignTicketToAgent(@PathVariable Long ticketId, @PathVariable Long agentId) {
        User agent = userService.getUserById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));
        Ticket updatedTicket = ticketService.assignToAgent(ticketId, agent);
        return ResponseEntity.ok(new TicketResponse(
                updatedTicket.getId(),
                updatedTicket.getSubject(),
                updatedTicket.getDescription(),
                updatedTicket.getStatus(),
                updatedTicket.getPriority(),
                updatedTicket.getCreatedAt(),
                updatedTicket.getUpdatedAt(),
                updatedTicket.getCreatedBy() != null ? updatedTicket.getCreatedBy().getUserName() : null,
                updatedTicket.getAssignedTo() != null ? updatedTicket.getAssignedTo().getUserName() : null
        ));
    }

    @PutMapping("/ticket/{ticketId}/status/{status}")
    public ResponseEntity<?> updateTicketStatus(@PathVariable Long ticketId, @PathVariable Status status) {
        Ticket updatedTicket = ticketService.updateStatus(ticketId, status);
        return ResponseEntity.ok(new TicketResponse(
                updatedTicket.getId(),
                updatedTicket.getSubject(),
                updatedTicket.getDescription(),
                updatedTicket.getStatus(),
                updatedTicket.getPriority(),
                updatedTicket.getCreatedAt(),
                updatedTicket.getUpdatedAt(),
                updatedTicket.getCreatedBy() != null ? updatedTicket.getCreatedBy().getUserName() : null,
                updatedTicket.getAssignedTo() != null ? updatedTicket.getAssignedTo().getUserName() : null
        ));
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @DeleteMapping("/ticket/{id}")
    public ResponseEntity<?> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.ok("Ticket deleted successfully");
    }
}
