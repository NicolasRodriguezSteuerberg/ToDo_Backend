package com.nsteuerberg.ToDo.Infrastructure.persistance.repository;

import com.nsteuerberg.ToDo.Infrastructure.persistance.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISpringTaskRepository extends JpaRepository<TaskEntity, Long> {
    @Query("SELECT t FROM TaskEntity t where t.userId=:userId")
    List<TaskEntity> findAll(Long userId);
}
