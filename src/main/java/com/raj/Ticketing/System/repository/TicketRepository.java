package com.raj.Ticketing.System.repository;

import com.raj.Ticketing.System.entity.Ticket;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.enums.Priority;
import com.raj.Ticketing.System.enums.Status;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
    @EntityGraph(attributePaths = {"createdBy", "assignedTo"})
    List<Ticket> findByCreatedBy(User user);

    @EntityGraph(attributePaths = {"createdBy", "assignedTo"})
    List<Ticket>  findByAssignedTo(User user);

    @Query("SELECT t FROM Ticket t WHERE " +
            "(:status IS NULL OR t.status = :status) AND " +
            "(:priority IS NULL OR t.priority = :priority) AND " +
            "(:keyword IS NULL OR (" +
            "LOWER(t.subject) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))))")
    List<Ticket> searchTickets(
            @Param("status") Status status,
            @Param("priority") Priority priority,
            @Param("keyword") String keyword
    );
    @EntityGraph(attributePaths = {"createdBy", "assignedTo"})
    Optional<Ticket> findById(Long id);

    @EntityGraph(attributePaths = {"createdBy", "assignedTo"})
    List<Ticket> findAll();
}
