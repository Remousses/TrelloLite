package com.remousses.trello_lite.service;

import com.remousses.trello_lite.component.ModelMapperCustomize;
import com.remousses.trello_lite.model.dto.TaskDto;
import com.remousses.trello_lite.model.entity.Task;
import com.remousses.trello_lite.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final ModelMapperCustomize modelMapper;

    public Set<TaskDto> getAll() {
        return modelMapper.map(new HashSet<>(taskRepository.findAll()), TaskDto.class);
    }

    public Set<TaskDto> getByProject(Long projectId) {
        return modelMapper.map(new HashSet<>(taskRepository.findByProjectId(projectId)), TaskDto.class);
    }

    public Optional<TaskDto> getById(Long id) {
        return taskRepository.findById(id).map(task -> modelMapper.map(task, TaskDto.class));
    }

    public TaskDto save(Task task) {
        return modelMapper.map(taskRepository.save(task), TaskDto.class);
    }

    public void delete(Long id) {
        taskRepository.deleteById(id);
    }
}