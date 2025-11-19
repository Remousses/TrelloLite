package com.remousses.trello_lite.controller;

import com.remousses.trello_lite.model.dto.TaskDto;
import com.remousses.trello_lite.model.entity.Task;
import com.remousses.trello_lite.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public Set<TaskDto> getAll() {
        return taskService.getAll();
    }

    @GetMapping("/project/{projectId}")
    public Set<TaskDto> getByProject(@PathVariable Long projectId) {
        return taskService.getByProject(projectId);
    }

    @PostMapping
    public TaskDto create(@RequestBody Task task) {
        return taskService.save(task);
    }

    @GetMapping("/{id}")
    public TaskDto getById(@PathVariable Long id) {
        return taskService.getById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }
}