package com.nsteuerberg.ToDo.application.usescase;

import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.exceptions.ResourceNotFoundException;
import com.nsteuerberg.ToDo.application.exceptions.TaskAccessDeniedException;
import com.nsteuerberg.ToDo.application.mapper.TaskMapper;
import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.application.interfaces.IMarkTaskUseCase;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;

public class MarkTaskUseCaseImpl implements IMarkTaskUseCase {
    private final ITaskRepository repository;

    public MarkTaskUseCaseImpl(ITaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public TaskResponse execute(Long id, Long userId) {
        Task task = repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException(
                        String.format("Task with id: %s doesn't exists", id)
                )
        );
        if (task.getUserId() != userId) throw new TaskAccessDeniedException(
                String.format("Not permission to update the task %s", task.getId())
        );
        task.markCompleted();
        Task updatedTask = repository.save(task);
        return TaskMapper.toDTO(updatedTask);
    }
}
