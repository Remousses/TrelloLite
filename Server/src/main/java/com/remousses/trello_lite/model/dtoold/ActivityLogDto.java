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
public class ActivityLogDto {
    private Long id;
    private UserDto user;
    private String entityType;
    private Long entityId;
    private String action;
    private String details;
    private LocalDateTime createdAt;
}