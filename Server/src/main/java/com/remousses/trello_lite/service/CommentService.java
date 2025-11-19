package com.remousses.trello_lite.service;

import com.remousses.trello_lite.component.ModelMapperCustomize;
import com.remousses.trello_lite.model.dto.CommentDto;
import com.remousses.trello_lite.model.entity.Comment;
import com.remousses.trello_lite.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final ModelMapperCustomize modelMapper;

    public List<CommentDto> getByTask(Long taskId) {
        return modelMapper.map(commentRepository.findByTaskId(taskId), CommentDto.class);
    }

    public CommentDto save(Comment comment) {
        return modelMapper.map(commentRepository.save(comment), CommentDto.class);
    }
}