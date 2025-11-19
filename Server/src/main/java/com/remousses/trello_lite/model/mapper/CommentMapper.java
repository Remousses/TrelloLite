package com.remousses.trello_lite.model.mapper;

import com.remousses.trello_lite.model.dto.CommentDto;
import com.remousses.trello_lite.model.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Named("CommentMapper")
@Mapper(uses = {TaskMapper.class, UserMapper.class})
public interface CommentMapper {
    CommentMapper INSTANCE = Mappers.getMapper(CommentMapper.class);

    CommentDto toDto(Comment comment);

//    @Named("toDtoWithoutTask")
//    default CommentDto toDtoWithoutTask(Comment comment) {
//        if (comment == null) return null;
//        return new CommentDto(
//                comment.getId(),
//                null, // task
//                UserMapper.INSTANCE.toDtoWithoutCollections(comment.getUser()),
//                comment.getContent(),
//                comment.getCreatedAt()
//        );
//    }
}