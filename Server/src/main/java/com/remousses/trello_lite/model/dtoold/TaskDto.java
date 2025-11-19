package com.remousses.trello_lite.model.dtoold;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String priority;
    private LocalDate dueDate;
    private UserDto createdBy;
    private UserDto assignedTo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<CommentDto> comments;
}
//public record TaskDto(
//        Long id,
//        String title,
//        String description,
//        String status,
//        String priority,
//        LocalDate dueDate,
//        UserDto createdBy,
//        UserDto assignedTo,
//        List<CommentDto> comments
//) {
//}