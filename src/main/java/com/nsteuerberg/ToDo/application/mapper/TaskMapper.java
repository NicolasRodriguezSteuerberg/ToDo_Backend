package com.nsteuerberg.ToDo.application.mapper;

import com.nsteuerberg.ToDo.application.dto.request.CreateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.request.UpdateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.domain.model.Task;

public class TaskMapper {
    public static TaskResponse toDTO(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted()
        );
    }

    public static Task toDomain(CreateTaskRequest request, Long userId) {
        return new Task(
                request.title(),
                request.description(),
                userId
        );
    }

    public static Task updateTask(Task task, UpdateTaskRequest request) {
        task.update(request.title(), request.description(), request.completed());
        return task;
    }
}
