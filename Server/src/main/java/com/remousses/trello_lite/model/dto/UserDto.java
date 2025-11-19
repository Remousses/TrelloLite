package com.remousses.trello_lite.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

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