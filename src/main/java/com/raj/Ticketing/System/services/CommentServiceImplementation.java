package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.repository.CommentRepository;
import com.raj.Ticketing.System.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImplementation implements CommentsService {

    private final CommentRepository commentRepository;
    private final TicketRepository ticketRepository;

    @Override
    public Comment addComment(Long ticketId, User user, String comment) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        Comment newComment = new Comment();
        newComment.setMessage(comment);
        newComment.setUser(user);
        newComment.setTicket(ticket);
        newComment.setCreatedAt(LocalDateTime.now());

        return commentRepository.save(newComment);
    }

    @Override
    public List<Comment> getCommentsByTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        return commentRepository.findByTicket(ticket);
    }
}
