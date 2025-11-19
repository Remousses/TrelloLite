package com.remousses.trello_lite.model.mapper;

import com.remousses.trello_lite.model.dto.ProjectMemberDto;
import com.remousses.trello_lite.model.entity.ProjectMember;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Named("ProjectMemberMapper")
@Mapper(uses = {UserMapper.class, ProjectMapper.class})
public interface ProjectMemberMapper {
    ProjectMemberMapper INSTANCE = Mappers.getMapper(ProjectMemberMapper.class);

    ProjectMemberDto toDto(ProjectMember member);

//    @Named("toDtoWithoutProject")
//    default ProjectMemberDto toDtoWithoutProject(ProjectMember member) {
//        if (member == null) return null;
//        return new ProjectMemberDto(
//                UserMapper.INSTANCE.toDtoWithoutCollections(member.getUser()),
//                null, // project
//                member.getRole(),
//                member.getJoinedAt()
//        );
//    }
}