package com.nsteuerberg.ToDo.application.usescase;

import com.nsteuerberg.ToDo.application.exceptions.ResourceNotFoundException;
import com.nsteuerberg.ToDo.application.exceptions.TaskAccessDeniedException;
import com.nsteuerberg.ToDo.application.interfaces.IDeleteTaskUseCase;
import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;

public class DeleteTaskUseCaseImpl implements IDeleteTaskUseCase {
    private final ITaskRepository repository;

    public DeleteTaskUseCaseImpl(ITaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public void execute(Long taskId, Long userId) {
        Task task = repository.findById(taskId).orElseThrow(
                () -> new ResourceNotFoundException(
                        String.format("Task with id: %s not exists", taskId)
                )
        );
        if (task.getUserId() != userId) throw new TaskAccessDeniedException(
                String.format("Insufficient permissions to delete task with id %s", taskId)
        );
        repository.deleteById(taskId);
    }
}
