package com.remousses.trello_lite.service;

import com.remousses.trello_lite.component.ModelMapperCustomize;
import com.remousses.trello_lite.model.dto.ProjectDto;
import com.remousses.trello_lite.model.entity.Project;
import com.remousses.trello_lite.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final ModelMapperCustomize modelMapper;

    @Transactional
    public List<ProjectDto> getAll() {
        List<ProjectDto> projects = new ArrayList<>();
        projectRepository.findAll().forEach(project -> {
            Hibernate.initialize(project.getTasks());       // Set<Task>
            Hibernate.initialize(project.getMembers());
            project.setTasks(new HashSet<>(project.getTasks()));
            project.setMembers(new HashSet<>(project.getMembers()));
            projects.add(modelMapper.map(project, ProjectDto.class));
        });
        return projects;
    }

    @Transactional
    public Project getById(Long id) {
        Optional<Project> opt = projectRepository.findById(id);
        if (opt.isPresent()) {
            final Project project = opt.get();
//            Hibernate.initialize(project.getTasks());
//            Hibernate.initialize(project.getMembers());
//            return modelMapper.map(project, ProjectDto.class);
            return project;
        }
        return null;
    }

    @Transactional
    public ProjectDto save(Project project) {
        return modelMapper.map(projectRepository.save(project), ProjectDto.class);
    }

    @Transactional
    public void delete(Long id) {
        projectRepository.deleteById(id);
    }
}