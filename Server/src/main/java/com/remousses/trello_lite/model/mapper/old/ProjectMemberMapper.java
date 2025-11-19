package com.remousses.trello_lite.model.mapper.old;

//@Named("ProjectMemberMapper")
//@Mapper(
//        componentModel = "spring",
//        unmappedTargetPolicy = ReportingPolicy.IGNORE,
//        uses = {UserMapper.class, ProjectMapper.class}
//)
//public interface ProjectMemberMapper {
//
//    // ------- LIGHT -------
//    @Named("toDto")
//    @Mapping(target = "project", qualifiedByName = "toDto")
//    @Mapping(target = "user", qualifiedByName = "toDto")
//    ProjectMemberDto toDto(ProjectMember pm);
//
//    // ------- FULL -------
//    @Named("toProjectMemberFull")
//    @Mapping(target = "project", qualifiedByName = "toProjectFull")
//    @Mapping(target = "user", qualifiedByName = "toUserFull")
//    ProjectMemberDto toProjectMemberFull(ProjectMember pm);
//
//    // ------- COLLECTIONS -------
//    @Named("toProjectMemberSimpleSet")
//    Set<ProjectMemberDto> toProjectMemberSimpleSet(Set<ProjectMember> members);
//}