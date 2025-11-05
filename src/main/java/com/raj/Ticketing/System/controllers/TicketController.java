package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Priority;
import com.raj.Ticketing.System.enums.Status;
import com.raj.Ticketing.System.services.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ticketService.GetTicketById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @PutMapping("/{id}/status")
    public ResponseEntity<Ticket> updateStatus(@PathVariable Long id, @RequestParam Status status) {
        return ResponseEntity.ok(ticketService.updateStatus(id, status));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/assign/{agentId}")
    public ResponseEntity<Ticket> assignTicket(@PathVariable Long id, @PathVariable Long agentId) {
        User agent = new User();
        agent.setId(agentId);
        return ResponseEntity.ok(ticketService.assignToAgent(id, agent));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    @GetMapping("/search")
    public ResponseEntity<?> searchTickets(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String keyword
    ) {
        Status statusEnum = null;
        Priority priorityEnum = null;
        try {
            if (status != null && !status.isBlank()) {
                statusEnum = Status.valueOf(status.trim().toUpperCase());
            }
            if (priority != null && !priority.isBlank()) {
                priorityEnum = Priority.valueOf(priority.trim().toUpperCase());
            }
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body("Invalid status or priority value");
        }

        List<Ticket> result = ticketService.searchTickets(statusEnum, priorityEnum, keyword);
        return ResponseEntity.ok(result);
    }
}
