package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Priority;
import com.raj.Ticketing.System.enums.Status;

import java.util.List;
import java.util.Optional;

public interface TicketService {

    Ticket createTicket(Ticket ticket,User user);
    List<Ticket> getAllTickets();
    Optional<Ticket> GetTicketById(Long id);
    List<Ticket> getTicketsByUser(User user);
    List<Ticket> getTicketByAgent(User agent);

    Ticket updateStatus(Long id, Status status);
    Ticket assignToAgent(Long ticketId,User user);
    void deleteTicket(Long id);

    List<Ticket> searchTickets(Status status, Priority priority, String keyword);


}
