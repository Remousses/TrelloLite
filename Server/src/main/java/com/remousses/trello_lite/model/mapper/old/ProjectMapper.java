package com.remousses.trello_lite.model.mapper.old;

//@Named("ProjectMapper")
//@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
//        uses = {UserMapper.class, TaskMapper.class, ProjectMemberMapper.class})
//public interface ProjectMapper {
//
//    // ------- LIGHT (évite cycles) -------
//    @Named("toDto")
//    @Mapping(target = "tasks", ignore = true)
//    @Mapping(target = "members", ignore = true)
//    @Mapping(target = "createdBy", qualifiedByName = "toDto")
//    ProjectDto toDto(Project project);
//
//    // ------- FULL WITH RELATIONS -------
//    @Named("toProjectFull")
//    @Mapping(target = "createdBy", qualifiedByName = "toDto")
//    @Mapping(target = "tasks", qualifiedByName = "toTaskSimpleSet")
//    @Mapping(target = "members", qualifiedByName = "toProjectMemberSimpleSet")
//    ProjectDto toProjectFull(Project project);
//
//    // ------- COLLECTIONS -------
//    @Named("toProjectSimpleList")
//    List<ProjectDto> toProjectSimpleList(List<Project> projects);
//
//    @Named("toProjectSimpleSet")
//    Set<ProjectDto> toProjectSimpleSet(Set<Project> projects);
//}