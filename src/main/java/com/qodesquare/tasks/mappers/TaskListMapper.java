package com.qodesquare.tasks.mappers;

import com.qodesquare.tasks.domain.dto.TaskListDto;
import com.qodesquare.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);
}
