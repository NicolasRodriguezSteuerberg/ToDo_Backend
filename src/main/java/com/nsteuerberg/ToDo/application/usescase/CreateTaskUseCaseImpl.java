package com.nsteuerberg.ToDo.application.usescase;

import com.nsteuerberg.ToDo.application.dto.request.CreateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.mapper.TaskMapper;
import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.application.interfaces.ICreateTaskUseCase;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;

public class CreateTaskUseCaseImpl implements ICreateTaskUseCase {
    private final ITaskRepository repository;

    public CreateTaskUseCaseImpl(ITaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public TaskResponse execute(CreateTaskRequest request, Long userId) {
        Task task = TaskMapper.toDomain(request, userId);
        return TaskMapper.toDTO(repository.save(task));
    }
}
