package com.remousses.trello_lite.service;

import com.remousses.trello_lite.model.entity.Comment;
import com.remousses.trello_lite.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;

    public List<Comment> getByTask(Long taskId) {
        return commentRepository.findByTaskId(taskId);
    }

    public Comment save(Comment comment) {
        return commentRepository.save(comment);
    }
}