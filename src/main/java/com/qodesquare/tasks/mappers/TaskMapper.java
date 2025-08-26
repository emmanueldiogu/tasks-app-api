package com.qodesquare.tasks.mappers;

import com.qodesquare.tasks.domain.dto.TaskDto;
import com.qodesquare.tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);
}
