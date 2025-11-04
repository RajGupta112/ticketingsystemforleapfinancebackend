package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;

import java.util.List;

public interface CommentsService {
    Comment addComment(String message, User user, Ticket ticket);
    List<Comment>   getCommentsByTicket(Ticket ticket);

}
