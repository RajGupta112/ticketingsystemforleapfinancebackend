package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImplimentation implements CommentsService{
      private  final CommentRepository commentRepository;
    @Override
    public Comment addComment(String message, User user, Ticket ticket) {
        Comment comment = new Comment();
        comment.setMessage(message);
        comment.setUser(user);
        comment.setTicket(ticket);
        comment.setCreatedAt(LocalDateTime.now());
        return commentRepository.save(comment);

    }

    @Override
    public List<Comment> getCommentsByTicket(Ticket ticket) {
         return commentRepository.findByTicket(ticket);
    }
}
