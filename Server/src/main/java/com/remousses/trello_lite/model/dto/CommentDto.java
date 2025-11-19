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
public class CommentDto {
    private Long id;
    private String content;
    private LocalDateTime createdAt;

    private UserDto user;
}

//public record CommentDto(
//        Long id,
//        TaskDto task,
//        UserDto user,
//        String content,
//        LocalDateTime createdAt
//) {
//}