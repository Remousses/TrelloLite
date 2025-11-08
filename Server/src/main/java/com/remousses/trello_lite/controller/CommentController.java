package com.remousses.trello_lite.controller;

import com.remousses.trello_lite.model.entity.Comment;
import com.remousses.trello_lite.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
@CrossOrigin
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/task/{taskId}")
    public List<Comment> getByTask(@PathVariable Long taskId) {
        return commentService.getByTask(taskId);
    }

    @PostMapping
    public Comment create(@RequestBody Comment comment) {
        return commentService.save(comment);
    }
}