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
public class TicketServiceImplimentation implements TicketService{


    private final TicketRepository ticketRepository;

    @Override
    public Ticket createTicket(Ticket ticket) {

        if (ticket.getStatus() == null) {
            ticket.setStatus(Status.OPEN);
        }
        if (ticket.getPriority() == null) {
            ticket.setPriority(Priority.MEDIUM);
        }

        Ticket ticket1= new Ticket();
        ticket1.setSubject(ticket.getSubject());
        ticket1.setDescription(ticket.getDescription());
        ticket1.setComments(ticket.getComments());
        ticket1.setAssignedTo(ticket.getAssignedTo());
        ticket1.setCreatedAt(LocalDateTime.now());
        ticket1.setUpdatedAt(LocalDateTime.now());
         Ticket savedTicket= ticketRepository.save(ticket1);
        return savedTicket;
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
    public List<Ticket> getTicketByUser( User user) {
        return   ticketRepository.findByCreatedBy(user);
    }

    @Override
    public List<Ticket> getTicketByAgent(User agent) {
        return ticketRepository.findByAssignedTo(agent);
    }

        public Ticket updateStatus(Long id, Status status) {
            Ticket ticket = ticketRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Ticket not found"));
            ticket.setStatus(status);
            return ticketRepository.save(ticket);
        }

    @Override
    public Ticket assignToAgent(Long ticketId, User agent) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setAssignedTo(agent);
        return ticketRepository.save(ticket);
    }

    @Override
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
