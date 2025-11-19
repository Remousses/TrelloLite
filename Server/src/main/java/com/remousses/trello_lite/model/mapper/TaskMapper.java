package com.remousses.trello_lite.model.mapper;

import com.remousses.trello_lite.model.dto.TaskDto;
import com.remousses.trello_lite.model.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Named("TaskMapper")
@Mapper(uses = {CommentMapper.class, UserMapper.class})
public interface TaskMapper {
    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    TaskDto toDto(Task task);

//    @Named("toDtoWithoutProject")
//    default TaskDto toDtoWithoutProject(Task task) {
//        if (task == null) return null;
//        return new TaskDto(
//                task.getId(),
//                null, // project
//                task.getTitle(),
//                task.getDescription(),
//                task.getStatus(),
//                task.getPriority(),
//                task.getDueDate(),
//                UserMapper.INSTANCE.toDtoWithoutCollections(task.getCreatedBy()),
//                UserMapper.INSTANCE.toDtoWithoutCollections(task.getAssignedTo()),
//                task.getCreatedAt(),
//                task.getUpdatedAt(),
//                task.getComments() == null ? Collections.emptyList() :
//                        task.getComments().stream().map(CommentMapper.INSTANCE::toDtoWithoutTask).toList()
//        );
//    }
}