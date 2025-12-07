package com.nsteuerberg.ToDo.application.usescase;

import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.exceptions.TaskAccessDeniedException;
import com.nsteuerberg.ToDo.application.exceptions.ResourceNotFoundException;
import com.nsteuerberg.ToDo.application.mapper.TaskMapper;
import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.application.interfaces.IGetTaskUseCase;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;

public class GetTaskUseCaseImpl implements IGetTaskUseCase {
    private final ITaskRepository repository;

    public GetTaskUseCaseImpl(ITaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public TaskResponse execute(Long id, Long userId) {
        Task task = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
                String.format("Task with id: %s doesn't exists", id)
        ));
        if (userId != task.getUserId()) throw new TaskAccessDeniedException(
                String.format("Can't access to task %s", task.getId())
        );
        return TaskMapper.toDTO(task);
    }
}
