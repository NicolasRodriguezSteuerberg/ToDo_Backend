package com.nsteuerberg.ToDo.domain;


import com.nsteuerberg.ToDo.domain.exceptions.InvalidCreateException;
import com.nsteuerberg.ToDo.domain.exceptions.InvalidOperationException;
import com.nsteuerberg.ToDo.domain.exceptions.InvalidUpdateException;
import com.nsteuerberg.ToDo.domain.model.Task;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class TaskDomainTest {

    @Test
    void createTask_shouldCreate() {
        assertNotNull(new Task("Test", "", 1L));
    }

    @Test
    void createTask_shouldThrowException() {
        assertAll(
                "Task can't be created without a valid title",
                () -> assertThrows(
                        InvalidCreateException.class,
                        () -> new Task("", "Test fail", 1L)
                ),
                () -> assertThrows(
                        InvalidCreateException.class,
                        () -> new Task(null, "", 1L)
                ),
                () -> assertThrows(
                        InvalidCreateException.class,
                        () -> new Task("       ", "", 1L)
                ),
                () -> assertThrows(
                        InvalidCreateException.class,
                        () -> new Task("hola", "", null)
                )
        );
    }

    @Test
    void updateTitle_shouldAccept() {
        Task task = new Task("Test", "test", 1l);
        assertAll(
                () -> assertDoesNotThrow(() -> task.update("     Title changed     ", null, null)),
                () -> assertEquals("Title changed", task.getTitle())
        );
    }

    @Test
    void updateDescription_shouldAccept() {
        Task task = new Task("Test", "change description", 1l);
        assertAll(
                () -> assertDoesNotThrow(
                        () -> task.update(null, "      Description changed      ", null)
                ),
                () -> assertEquals("Description changed", task.getDescription())
        );
    }

    @Test
    void updateTitleOrDescription_shouldNotAffectCompleted() {
        Task task = new Task("a", "b", 1l);
        task.markCompleted();
        Instant finishedAt = task.getFinishedAt();

        task.update("Abc", "asljkdflas",null);
        assertTrue(finishedAt == task.getFinishedAt());
    }

    @Test
    void updateMark_shouldAccept() {
        Task task = new Task("Test", "cahnge complete", 1l);
        assertAll(
                () -> assertDoesNotThrow(
                        () -> task.update(null, null, true)
                ),
                () -> assertTrue(task.getCompleted()),
                () -> assertDoesNotThrow(
                        () -> task.update(null, null, false)
                ),
                () -> assertFalse(task.getCompleted())
        );
    }

    @Test
    void updateTaskEmptyValues_shouldThrows() {
        Task task = new Task("Test", "fail", 1L);
        assertAll(
                () -> assertThrows(
                        InvalidUpdateException.class,
                        () -> task.update(null, null, null)
                ),
                () -> assertThrows(
                        InvalidUpdateException.class,
                        () -> task.update(" ", " ", null)
                ),
                () -> assertThrows(
                        InvalidUpdateException.class,
                        () -> task.update(null, "", null)
                ),
                () -> assertThrows(
                        InvalidUpdateException.class,
                        () -> task.update("", null, null)
                )
        );
    }

    @Test
    void updateComplete_shouldAccept() {
        Task task = new Task("test", "complete tests", 1l);
        assertAll(
                () -> assertDoesNotThrow(() -> task.markCompleted()),
                () -> assertTrue(task.getCompleted()),
                () -> assertNotNull(task.getFinishedAt())
        );
        assertAll(
                () -> assertDoesNotThrow(() -> task.unmarkCompleted()),
                () -> assertFalse(task.getCompleted()),
                () -> assertNull(task.getFinishedAt())
        );
    }

    @Test
    void markCompleted_shouldThrowsWhenCompleted() {
        Task task = new Task("t", "t", 1L);
        task.markCompleted();
        assertThrows(
                InvalidOperationException.class,
                task::markCompleted
        );
    }

    @Test
    void unmarkComplete_shouldThrowsWhenUnfinished() {
        Task task = new Task("t", "t", 1L);
        assertThrows(
                InvalidOperationException.class,
                task::unmarkCompleted
        );
    }

}