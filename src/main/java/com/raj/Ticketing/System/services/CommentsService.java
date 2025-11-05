package com.raj.Ticketing.System.services;

import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;

import java.util.List;

public interface CommentsService {
    Comment addComment(Long ticketId, User user, String comment);
    List<Comment>   getCommentsByTicket(Long ticketId);

}
