package com.remousses.trello_lite.model.mapper.old;

//@Named("TaskMapper")
//@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
//        uses = {ProjectMapper.class, UserMapper.class, CommentMapper.class})
//public interface TaskMapper {
//
//    // ------- LIGHT -------
//    @Named("toDto")
//    @Mapping(target = "project", ignore = true)
//    @Mapping(target = "createdBy", qualifiedByName = "toDto")
//    @Mapping(target = "assignedTo", qualifiedByName = "toDto")
//    @Mapping(target = "comments", ignore = true)
//    TaskDto toDto(Task task);
//
//    // ------- FULL WITH RELATIONS -------
//    @Named("toTaskFull")
//    @Mapping(target = "project", qualifiedByName = "toProjectFull")
//    @Mapping(target = "createdBy", qualifiedByName = "toUserFull")
//    @Mapping(target = "assignedTo", qualifiedByName = "toUserFull")
//    @Mapping(target = "comments", qualifiedByName = "toCommentSimpleList")
//    TaskDto toTaskFull(Task task);
//
//    // ------- COLLECTIONS -------
//    @Named("toTaskSimpleSet")
//    Set<TaskDto> toTaskSimpleSet(Set<Task> tasks);
//}