package com.nsteuerberg.ToDo.Infrastructure.persistance.repository;

import com.nsteuerberg.ToDo.domain.model.Task;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;
import com.nsteuerberg.ToDo.Infrastructure.presentation.mapper.MapperTaskInfra;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository implements ITaskRepository {
    private final ISpringTaskRepository repository;

    public TaskRepository(ISpringTaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task save(Task task) {
        return MapperTaskInfra.toTask(
                repository.save(
                        MapperTaskInfra.toEntity(task)
                )
        );
    }

    @Override
    public List<Task> findAll(Long userId) {
        return repository.findAll(userId).stream()
                .map(MapperTaskInfra::toTask)
                .toList();
    }

    @Override
    public Optional<Task> findById(Long id) {
        return repository.findById(id)
                .map(MapperTaskInfra::toTask);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
