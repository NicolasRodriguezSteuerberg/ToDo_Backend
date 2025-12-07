package com.nsteuerberg.ToDo.application.usescase;

import com.nsteuerberg.ToDo.application.dto.request.UpdateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.exceptions.ResourceNotFoundException;
import com.nsteuerberg.ToDo.application.exceptions.TaskAccessDeniedException;
import com.nsteuerberg.ToDo.application.mapper.TaskMapper;
import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.application.interfaces.IUpdateTaskUseCase;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;

public class UpdateTaskUseCaseImpl implements IUpdateTaskUseCase {
    private final ITaskRepository repository;

    public UpdateTaskUseCaseImpl(ITaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public TaskResponse execute(Long id, UpdateTaskRequest request, Long userId) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("Task with id: {} doesn't exists", id)
                ));
        if (task.getUserId() != userId) throw new TaskAccessDeniedException(
                String.format("Insufficient permissions to update task with id %s", id)
        );
        task = TaskMapper.updateTask(task, request);
        Task updatedTask = repository.save(task);
        return TaskMapper.toDTO(updatedTask);
    }
}
