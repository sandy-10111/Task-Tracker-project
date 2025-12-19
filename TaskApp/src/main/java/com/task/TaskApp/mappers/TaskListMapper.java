package com.task.TaskApp.mappers;


import com.task.TaskApp.domain.dto.TaskListDto;
import com.task.TaskApp.domain.entities.TaskList;

public interface TaskListMapper {

   TaskList fromDto(TaskListDto taskListDto);

   TaskListDto toDto(TaskList taskList);
}
