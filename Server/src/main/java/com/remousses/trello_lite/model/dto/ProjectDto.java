package com.remousses.trello_lite.model.dto;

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
public class ProjectDto {
    private Long id;
    private String name;
    private String description;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private UserDto createdBy;
    private Set<TaskDto> tasks;
    private Set<ProjectMemberDto> members;
}

//public record ProjectDto(
//        Long id,
//        String name,
//        String description,
//        String status,
//        Set<TaskDto> tasks,
//        Set<ProjectMemberDto> members
//) {
//}