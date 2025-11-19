package com.remousses.trello_lite.controller;

import com.remousses.trello_lite.model.dto.ProjectDto;
import com.remousses.trello_lite.model.entity.Project;
import com.remousses.trello_lite.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping
    public List<ProjectDto> getAll() {
        return projectService.getAll();
    }

    @PostMapping
    public ProjectDto create(@RequestBody Project project) {
        return projectService.save(project);
    }

    @GetMapping("/{id}")
    public ProjectDto getById(@PathVariable Long id) {
        return projectService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        projectService.delete(id);
    }

    @GetMapping("/test-token")
    public ResponseEntity<String> testToken(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok("Token reçu pour: " + jwt.getClaim("preferred_username"));
    }
}