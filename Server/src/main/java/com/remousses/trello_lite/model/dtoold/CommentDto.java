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
public class CommentDto {
    private Long id;
    private Long taskId;
    private UserDto user;
    private String content;
    private LocalDateTime createdAt;
}

//public record CommentDto(
//        Long id,
//        TaskDto task,
//        UserDto user,
//        String content,
//        LocalDateTime createdAt
//) {
//}