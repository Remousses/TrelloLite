package com.remousses.trello_lite.model.dtoold;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDashboardDto {
    private Long id;
    private String name;
    private String description;
    private String status;
}