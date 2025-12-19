package com.task.TaskApp.mappers;

import com.task.TaskApp.domain.dto.TaskDto;
import com.task.TaskApp.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
