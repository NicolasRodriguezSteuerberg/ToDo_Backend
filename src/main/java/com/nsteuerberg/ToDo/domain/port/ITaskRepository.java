package com.nsteuerberg.ToDo.domain.port;

import com.nsteuerberg.ToDo.domain.model.Task;

import java.util.List;
import java.util.Optional;

public interface ITaskRepository {
    Task save(Task task);
    List<Task> findAll(Long userId);
    Optional<Task> findById(Long id);
    void deleteById(Long id);
}
