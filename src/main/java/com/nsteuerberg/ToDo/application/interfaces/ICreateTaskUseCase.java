package com.nsteuerberg.ToDo.application.interfaces;

import com.nsteuerberg.ToDo.application.dto.request.CreateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;

public interface ICreateTaskUseCase {
    TaskResponse execute(CreateTaskRequest request, Long userId);
}
