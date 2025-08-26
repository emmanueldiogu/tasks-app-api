package com.qodesquare.tasks.services;

import com.qodesquare.tasks.domain.entities.TaskList;

import java.util.List;

public interface TaskListService {
    List<TaskList> listTaskLists();
}
