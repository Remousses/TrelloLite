package com.remousses.trello_lite.model.mapper.old;

//@Named("UserMapper")
//@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {ProjectMapper.class, TaskMapper.class})
//public interface UserMapper {
//
//    // ------- LIGHT MAPPER (évite cycles) -------
//    @Named("toDto")
//    @Mapping(target = "createdProjects", ignore = true)
//    @Mapping(target = "createdTasks", ignore = true)
//    @Mapping(target = "assignedTasks", ignore = true)
//    UserDto toDto(User user);
//
//    // ------- FULL WITH RELATIONS -------
//    @Named("toUserFull")
//    @Mapping(target = "createdProjects", qualifiedByName = "toProjectSimpleSet")
//    @Mapping(target = "createdTasks", qualifiedByName = "toTaskSimpleSet")
//    @Mapping(target = "assignedTasks", qualifiedByName = "toTaskSimpleSet")
//    UserDto toUserFull(User user);
//
//    // ------- COLLECTIONS -------
//    @Named("toUserSimpleSet")
//    Set<UserDto> toUserSimpleSet(Set<User> users);
//}