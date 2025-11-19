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
public class ProjectMemberDto {
    private Long userId;
    private Long projectId;

    private String role;
    private LocalDateTime joinedAt;

    private UserDto user;
}

//public record ProjectMemberDto(
//        UserDto user,
//        ProjectDto project,
//        String role,
//        LocalDateTime joinedAt
//) {
//}