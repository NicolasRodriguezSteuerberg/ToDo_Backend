package com.nsteuerberg.ToDo.application.interfaces;

import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;

public interface IGetTaskUseCase {
    TaskResponse execute(Long id, Long userId);
}
