package com.nsteuerberg.ToDo.Infrastructure.presentation.mapper;

import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.Infrastructure.persistance.entity.TaskEntity;

public class MapperTaskInfra {
    public static TaskEntity toEntity(Task task) {
        return TaskEntity.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .completed(task.getCompleted())
                .createdAt(task.getCreatedAt())
                .finishedAt(task.getFinishedAt())
                .userId(task.getUserId())
                .build();
    }

    public static Task toTask(TaskEntity task) {
        return Task.rehydrateBuilder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .createdAt(task.getCreatedAt())
                .completed(task.getCompleted())
                .finishedAt(task.getFinishedAt())
                .userId(task.getUserId())
                .build();
    }
}
