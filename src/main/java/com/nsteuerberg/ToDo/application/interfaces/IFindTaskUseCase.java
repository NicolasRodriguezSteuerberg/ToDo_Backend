package com.nsteuerberg.ToDo.application.interfaces;

import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;

import java.util.List;

public interface IFindTaskUseCase {
    List<TaskResponse> execute(Long userId);
}
