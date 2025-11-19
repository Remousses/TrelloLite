package com.remousses.trello_lite.model.mapper.old;

//@Named("CommentMapper")
//@Mapper(
//        componentModel = "spring",
//        unmappedTargetPolicy = ReportingPolicy.IGNORE,
//        uses = {UserMapper.class, TaskMapper.class}
//)
//public interface CommentMapper {
//
//    // ------- LIGHT -------
//    @Named("toDto")
//    @Mapping(target = "task", ignore = true)
//    @Mapping(target = "user", qualifiedByName = "toDto")
//    CommentDto toDto(Comment comment);
//
//    // ------- FULL WITH RELATIONS -------
//    @Named("toCommentFull")
//    @Mapping(target = "task", qualifiedByName = "toTaskFull")
//    @Mapping(target = "user", qualifiedByName = "toUserFull")
//    CommentDto toCommentFull(Comment comment);
//
//    // ------- COLLECTIONS -------
//    @Named("toCommentSimpleList")
//    List<CommentDto> toCommentSimpleList(List<Comment> comments);
//}