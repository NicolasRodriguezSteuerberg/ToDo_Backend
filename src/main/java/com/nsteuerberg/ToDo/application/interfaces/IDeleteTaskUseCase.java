package com.nsteuerberg.ToDo.application.interfaces;

public interface IDeleteTaskUseCase {
    void execute(Long taskId, Long userId);
}
