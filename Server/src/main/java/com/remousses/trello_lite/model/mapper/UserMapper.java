package com.remousses.trello_lite.model.mapper;

import com.remousses.trello_lite.model.dto.UserDto;
import com.remousses.trello_lite.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Named("UserMapper")
@Mapper
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toDto(User user);

//    @Named("toDtoWithoutCollections")
//    default UserDto toDtoWithoutCollections(User user) {
//        if (user == null) return null;
//        return new UserDto(
//                user.getId(),
//                user.getName(),
//                user.getEmail(),
//                user.getRole(),
//                user.getCreatedAt(),
//                Collections.emptySet(), // createdProjects
//                Collections.emptySet(), // createdTasks
//                Collections.emptySet()  // assignedTasks
//        );
//    }
}