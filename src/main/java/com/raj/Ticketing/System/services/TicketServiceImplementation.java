package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Priority;
import com.raj.Ticketing.System.enums.Status;
import com.raj.Ticketing.System.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketServiceImplementation implements TicketService {

    private final TicketRepository ticketRepository;

    private final  EmailService emailService;
    @Override
    public Ticket createTicket(Ticket ticket, User user) {
        if (ticket.getStatus() == null) {
            ticket.setStatus(Status.OPEN);
        }
        if (ticket.getPriority() == null) {
            ticket.setPriority(Priority.MEDIUM);
        }

        Ticket newTicket = new Ticket();
        newTicket.setSubject(ticket.getSubject());
        newTicket.setDescription(ticket.getDescription());
        newTicket.setPriority(ticket.getPriority());
        newTicket.setStatus(ticket.getStatus());
        newTicket.setCreatedBy(user);
        newTicket.setCreatedAt(LocalDateTime.now());
        newTicket.setUpdatedAt(LocalDateTime.now());

        return ticketRepository.save(newTicket);
    }

    @Override
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    @Override
    public Optional<Ticket> GetTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    @Override
    public List<Ticket> getTicketsByUser(User user) {
        return ticketRepository.findByCreatedBy(user);
    }

    @Override
    public List<Ticket> getTicketByAgent(User agent) {
        return ticketRepository.findByAssignedTo(agent);
    }

    @Override
    public Ticket updateStatus(Long id, Status status) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setStatus(status);
        ticket.setUpdatedAt(LocalDateTime.now());
        Ticket updated = ticketRepository.save(ticket);

        // ✉️ Notify user when resolved
        if (status == Status.RESOLVED && ticket.getCreatedBy() != null && ticket.getCreatedBy().getEmail() != null) {
            emailService.sendEmail(
                    ticket.getCreatedBy().getEmail(),
                    "✅ Your Ticket Has Been Resolved",
                    "Hello " + ticket.getCreatedBy().getUserName() + ",\n\n" +
                            "Your ticket has been marked as RESOLVED.\n" +
                            "Ticket ID: " + ticket.getId() + "\n" +
                            "Subject: " + ticket.getSubject() + "\n\n" +
                            "Thank you for using our service.\n\n- Ticketing System"
            );
        }

        return updated;
    }
    @Override
    public Ticket assignToAgent(Long ticketId, User agent) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setAssignedTo(agent);
        ticket.setUpdatedAt(LocalDateTime.now());
        Ticket updated = ticketRepository.save(ticket);

        // ✉️ Send email to agent
        if (agent.getEmail() != null) {
            emailService.sendEmail(
                    agent.getEmail(),
                    "🎫 New Ticket Assigned: " + ticket.getSubject(),
                    "Hello " + agent.getUserName() + ",\n\n" +
                            "A new ticket has been assigned to you:\n" +
                            "Ticket ID: " + ticket.getId() + "\n" +
                            "Subject: " + ticket.getSubject() + "\n" +
                            "Priority: " + ticket.getPriority() + "\n\n" +
                            "Please check your dashboard.\n\n- Ticketing System"
            );
        }

        return updated;
    }

    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }

    @Override
    public List<Ticket> searchTickets(Status status, Priority priority, String keyword) {
        String kw = (keyword == null || keyword.isBlank()) ? null : keyword.trim();
        return ticketRepository.searchTickets(status, priority, kw);
    }
}
