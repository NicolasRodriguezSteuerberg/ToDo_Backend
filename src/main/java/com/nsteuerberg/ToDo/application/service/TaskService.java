package com.nsteuerberg.ToDo.application.service;

import com.nsteuerberg.ToDo.application.dto.request.CreateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.request.UpdateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.interfaces.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final ICreateTaskUseCase createTaskUseCase;
    private final IDeleteTaskUseCase deleteTaskUseCase;
    private final IFindTaskUseCase findTaskUseCase;
    private final IGetTaskUseCase getTaskUseCase;
    private final IUpdateTaskUseCase updateTaskUseCase;
    private final IMarkTaskUseCase markTaskUseCase;
    private final IUnmarkTaskUseCase unmarkTaskUseCase;

    public TaskService(
            ICreateTaskUseCase createTaskUseCase, IDeleteTaskUseCase deleteTaskUseCase,
            IFindTaskUseCase findTaskUseCase, IGetTaskUseCase getTaskUseCase,
            IUpdateTaskUseCase updateTaskUseCase, IMarkTaskUseCase markTaskUseCase,
            IUnmarkTaskUseCase unmarkTaskUseCase
    ) {
        this.createTaskUseCase = createTaskUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
        this.findTaskUseCase = findTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
        this.markTaskUseCase = markTaskUseCase;
        this.unmarkTaskUseCase = unmarkTaskUseCase;
    }

    public TaskResponse saveTask(CreateTaskRequest request, Long userId) {
        return createTaskUseCase.execute(request, userId);
    }

    public void deleteTask(Long taskId, Long userId) {
        deleteTaskUseCase.execute(taskId, userId);
    }

    public TaskResponse findTask(Long taskId, Long userId) {
        return getTaskUseCase.execute(taskId, userId);
    }

    public List<TaskResponse> findTasks(Long userId) {
        return findTaskUseCase.execute(userId);
    }

    public TaskResponse updateTask(Long taskId, UpdateTaskRequest request, Long userId) {
        return updateTaskUseCase.execute(taskId, request, userId);
    }

    public TaskResponse markTask(Long taskId, Long userId) {
        return markTaskUseCase.execute(taskId, userId);
    }

    public TaskResponse unmarkTask(Long taskId, Long userId) {
        return unmarkTaskUseCase.execute(taskId, userId);
    }
}
