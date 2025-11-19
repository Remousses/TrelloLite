package com.remousses.trello_lite.model.dtoold;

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
    private UserDto user;
    private ProjectDto project;
    private String role;
    private LocalDateTime joinedAt;
}

//public record ProjectMemberDto(
//        UserDto user,
//        ProjectDto project,
//        String role,
//        LocalDateTime joinedAt
//) {
//}