package com.nsteuerberg.ToDo.application.usescase;

import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.mapper.TaskMapper;
import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.application.interfaces.IFindTaskUseCase;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;

import java.util.List;

public class FindTaskUseCaseImpl implements IFindTaskUseCase {
    private final ITaskRepository repository;

    public FindTaskUseCaseImpl(ITaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TaskResponse> execute(Long userId) {
        return repository.findAll(userId)
                .stream()
                .map(TaskMapper::toDTO)
                .toList();
    }
}
