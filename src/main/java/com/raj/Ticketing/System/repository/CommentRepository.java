package com.raj.Ticketing.System.repository;

import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Long> {

    List<Comment> findByTicket(Ticket ticket);
}
