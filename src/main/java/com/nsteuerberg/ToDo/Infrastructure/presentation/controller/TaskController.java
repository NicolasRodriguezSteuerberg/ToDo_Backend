package com.nsteuerberg.ToDo.Infrastructure.presentation.controller;

import com.nsteuerberg.ToDo.application.dto.request.CreateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.request.UpdateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("task")
public class TaskController {
    private final TaskService taskService;
    private final Long userId = 1L;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    //ToDo usuarios dinamicamente
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TaskResponse> getAllTasks() {
        return taskService.findTasks(userId);
    }

    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse getTaskById(@PathVariable Long id) {
        return taskService.findTask(id, userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse createTask(@RequestBody CreateTaskRequest request) {
        return taskService.saveTask(request, userId);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id, userId);
    }

    @PatchMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse updateTask(@PathVariable Long id, @RequestBody UpdateTaskRequest request) {
        return taskService.updateTask(id, request, userId);
    }

    @PatchMapping("mark/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse markTask(@PathVariable Long id) {
        return taskService.markTask(id, userId);
    }

    @PatchMapping("unmark/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse unmarkTask(@PathVariable Long id) {
        return taskService.unmarkTask(id, userId);
    }

}
