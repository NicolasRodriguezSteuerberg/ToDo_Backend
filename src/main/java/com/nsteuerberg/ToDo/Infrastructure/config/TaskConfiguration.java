package com.nsteuerberg.ToDo.Infrastructure.config;

import com.nsteuerberg.ToDo.application.interfaces.*;
import com.nsteuerberg.ToDo.application.usescase.*;
import com.nsteuerberg.ToDo.domain.port.ITaskRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TaskConfiguration {

    @Bean
    public ICreateTaskUseCase createTaskUseCase(ITaskRepository repository) {
        return new CreateTaskUseCaseImpl(repository);
    }

    @Bean
    public IFindTaskUseCase findTaskUseCase(ITaskRepository repository) {
        return new FindTaskUseCaseImpl(repository);
    }

    @Bean
    public IGetTaskUseCase getTaskUseCase(ITaskRepository repository) {
        return new GetTaskUseCaseImpl(repository);
    }

    @Bean
    public IDeleteTaskUseCase deleteTaskUseCase(ITaskRepository repository) {
        return new DeleteTaskUseCaseImpl(repository);
    }

    @Bean
    public IUpdateTaskUseCase updateTaskUseCase(ITaskRepository repository) {
        return new UpdateTaskUseCaseImpl(repository);
    }

    @Bean
    public IMarkTaskUseCase markTaskUseCase(ITaskRepository repository) {
        return new MarkTaskUseCaseImpl(repository);
    }

    @Bean
    public IUnmarkTaskUseCase unmarkTaskUseCase(ITaskRepository repository) {
        return new UnmarkTaskUseCase(repository);
    }

}
