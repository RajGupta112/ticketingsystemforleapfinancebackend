package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Status;
import com.raj.Ticketing.System.services.TicketService;
import com.raj.Ticketing.System.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final TicketService ticketService;

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/tickets")
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @GetMapping("/ticket/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable Long id) {
        return ticketService.GetTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/ticket/{ticketId}/assign/{agentId}")
    public ResponseEntity<?> assignTicketToAgent(@PathVariable Long ticketId, @PathVariable Long agentId) {
        User agent = userService.getUserById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));
        Ticket updatedTicket = ticketService.assignToAgent(ticketId, agent);
        return ResponseEntity.ok(updatedTicket);
    }

    @PutMapping("/ticket/{ticketId}/status/{status}")
    public ResponseEntity<?> updateTicketStatus(@PathVariable Long ticketId, @PathVariable Status status) {
        Ticket updatedTicket = ticketService.updateStatus(ticketId, status);
        return ResponseEntity.ok(updatedTicket);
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
