package com.nsteuerberg.ToDo.application.interfaces;

import com.nsteuerberg.ToDo.application.dto.request.UpdateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;

public interface IUpdateTaskUseCase {
    TaskResponse execute(Long id, UpdateTaskRequest request, Long userId);
}
