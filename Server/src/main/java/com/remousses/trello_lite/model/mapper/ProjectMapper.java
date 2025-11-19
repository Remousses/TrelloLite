package com.remousses.trello_lite.model.mapper;

import com.remousses.trello_lite.model.dto.ProjectDto;
import com.remousses.trello_lite.model.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Named("ProjectMapper")
@Mapper(uses = {TaskMapper.class, ProjectMemberMapper.class, UserMapper.class})
public interface ProjectMapper {
    ProjectMapper INSTANCE = Mappers.getMapper(ProjectMapper.class);

    ProjectDto toDto(Project project);

//    @Named("toDtoWithoutTasksAndMembers")
//    default ProjectDto toDtoWithoutTasksAndMembers(Project project) {
//        if (project == null) return null;
//        return new ProjectDto(
//                project.getId(),
//                project.getName(),
//                project.getDescription(),
//                project.getStatus(),
//                UserMapper.INSTANCE.toDtoWithoutCollections(project.getCreatedBy()),
//                project.getCreatedAt(),
//                Collections.emptySet(), // tasks
//                Collections.emptySet()  // members
//        );
//    }

//    @Named("toDtoTaskList")
//    default List<TaskDto> mapTasks(Set<Task> tasks) {
//        if (tasks == null) return Collections.emptyList();
//        return tasks.stream().map(TaskMapper.INSTANCE::toDtoWithoutProject).toList();
//    }
//
//    @Named("toDtoMemberList")
//    default List<ProjectMemberDto> mapMembers(Set<ProjectMember> members) {
//        if (members == null) return Collections.emptyList();
//        return members.stream().map(ProjectMemberMapper.INSTANCE::toDtoWithoutProject).toList();
//    }
}