package com.remousses.trello_lite.model.dtoold;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String role;
    private LocalDateTime createdAt;
    private Set<ProjectDto> createdProjects;
    private Set<TaskDto> createdTasks;
    private Set<TaskDto> assignedTasks;
}
//public record UserDto(
//        Long id,
//        String name,
//        String email,
//        String role,
//        LocalDateTime createdAt,
//        Set<ProjectDto> createdProjects,
//        Set<TaskDto> createdTasks,
//        Set<TaskDto> assignedTasks
//) {
//}