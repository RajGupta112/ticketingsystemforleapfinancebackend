package com.raj.Ticketing.System.controllers;

import com.raj.Ticketing.System.entity.Comment;
import com.raj.Ticketing.System.entity.User;
import com.raj.Ticketing.System.services.CommentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tickets")
public class CommentController {

    private final CommentsService commentsService;

    @PostMapping("/{ticketId}/comments")
    public ResponseEntity<Comment> addComment(
            @PathVariable Long ticketId,

            @AuthenticationPrincipal User user,
            @RequestParam String message
    ) {
        return ResponseEntity.ok(commentsService.addComment(ticketId,  user,message));
    }

    @GetMapping("/{ticketId}/comments")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long ticketId) {
        return ResponseEntity.ok(commentsService.getCommentsByTicket(ticketId));
    }
}
