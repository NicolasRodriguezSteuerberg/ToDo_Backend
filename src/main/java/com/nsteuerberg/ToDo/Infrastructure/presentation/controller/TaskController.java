package com.nsteuerberg.ToDo.Infrastructure.presentation.controller;

import com.nsteuerberg.ToDo.Infrastructure.presentation.ApiExceptionResponse;
import com.nsteuerberg.ToDo.application.dto.request.CreateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.request.UpdateTaskRequest;
import com.nsteuerberg.ToDo.application.dto.response.TaskResponse;
import com.nsteuerberg.ToDo.application.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "TASKS", description = "Gestión de las tareas de usuarios")
@RestController
@RequestMapping("task")
public class TaskController {
    private final TaskService taskService;
    private final Long userId = 1L;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    //ToDo usuarios dinamicamente

    @Operation(description = "Endpoint para recoger todas las tareas del usuario")
    @ApiResponse(responseCode = "200", description = "Tareas recogidas correctamente")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TaskResponse> getAllTasks() {
        return taskService.findTasks(userId);
    }

    @Operation(description = "Endpoint para recoger una tarea en específico")
    @ApiResponse(responseCode = "200",description = "Tarea recogida correctamente")
    @ApiResponse(responseCode = "403", description = "Error recogiendo la tarea, permisos insuficientes")
    @ApiResponse(responseCode = "404", description = "Error recogiendo la tarea, no existe")
    @GetMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse getTaskById(@PathVariable Long id) {
        return taskService.findTask(id, userId);
    }

    @Operation(description = "Endpoint para crear una tarea")
    @ApiResponse(responseCode = "200", description = "Tarea creada correctamente")
    @ApiResponse(responseCode = "400", description = "Error creando tarea por datos incorrectos")
    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse createTask(@RequestBody CreateTaskRequest request) {
        return taskService.saveTask(request, userId);
    }

    @Operation(description = "Endpoint para eliminar una tarea")
    @ApiResponse(responseCode = "202", description = "Tarea eliminada correctamente")
    @ApiResponse(responseCode = "403",description = "No se puede eliminar por falta de permisos")
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id, userId);
    }

    @Operation(description = "Endopoint para modificar una tarea")
    @ApiResponse(responseCode = "200",description = "Tarea modificada")
    @ApiResponse(responseCode = "400",description = "Datos incorrecto o opearcion invalida")
    @ApiResponse(responseCode = "403", description = "No se puede modificar la tarea por falta de permissos")
    @ApiResponse(responseCode = "404", description = "No existe la tarea")
    @PatchMapping("{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse updateTask(@PathVariable Long id, @RequestBody UpdateTaskRequest request) {
        return taskService.updateTask(id, request, userId);
    }

    @Operation(description = "Endpoint para marcar la tarea como completada")
    @ApiResponse(responseCode = "200", description = "Tarea marcada como completada correctamente")
    @ApiResponse(responseCode = "400", description = "Operacion incorrecta, no se puede marcar una tarea que ya estaba completada")
    @ApiResponse(responseCode = "403", description = "No se puede modificar la tarea por falta de permisos")
    @ApiResponse(responseCode = "404", description = "No existe la tarea")
    @PatchMapping("mark/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse markTask(@PathVariable Long id) {
        return taskService.markTask(id, userId);
    }

    @Operation(description = "Endpoint para desmarcar la tarea como no terminada")
    @ApiResponse(responseCode = "200", description = "Tarea desmarcada correctamente")
    @ApiResponse(responseCode = "400", description = "Operacion incorrecta, no se puede desmarcar una tarea que ya estaba sin terminar")
    @ApiResponse(responseCode = "403", description = "No se puede modificar la tarea por falta de permisos")
    @ApiResponse(responseCode = "404", description = "No existe la tarea")
    @PatchMapping("unmark/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TaskResponse unmarkTask(@PathVariable Long id) {
        return taskService.unmarkTask(id, userId);
    }

}
