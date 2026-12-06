package com.ozcansude.springbasics.TaskTests;


import com.ozcansude.springbasics.task.exception.TaskNotFoundException;
import com.ozcansude.springbasics.task.model.Task;
import com.ozcansude.springbasics.task.model.TaskStatus;
import com.ozcansude.springbasics.task.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;



public class TaskRepositoryTest {

    TaskRepository taskRepository;

    @BeforeEach
    void setUp(){
        taskRepository = new TaskRepository();
    }


    @Test
    public void shouldAddTask(){
        Task task = new Task(1L,
                "oop",
                "oop çalışması yap",
                TaskStatus.TODO);
        taskRepository.addTask(task);

        Task result = taskRepository.findTaskById(1L);

        assertEquals(task, result); // assertEquals(expected, actual);
    }

    @Test
    public void shouldNotAddTask(){
        Task task1 = new Task(
                2L,
                "oop",
                "oop çalış",
                TaskStatus.TODO
        );

        Task task2 = new Task(
          2L,
          "algoritma",
          "algoritma çalış",
          TaskStatus.TODO
        );

        taskRepository.addTask(task1);

        assertThrows(IllegalArgumentException.class,
            () -> taskRepository.addTask(task2));

        assertEquals(task1, taskRepository.findTaskById(2L));
        assertEquals(1, taskRepository.findAll().size());

    }

    @Test
    void shouldUpdateTask(){
        Task task1 = new Task(
          3L,
          "cv",
                "cv hazırla",
                TaskStatus.TODO
        );
        Task task2 = new Task(
                10L,
                "spring boot",
                "anotasyonları öğren",
                TaskStatus.IN_PROGRESS
        );
        taskRepository.addTask(task1);

        taskRepository.updateTask(3L, task2);

        Task result = taskRepository.findTaskById(3L);

        assertNotNull(result);

        assertEquals(3L, result.getId());
        assertEquals("spring boot", result.getTitle());
        assertEquals("anotasyonları öğren", result.getDescription());
        assertEquals(TaskStatus.IN_PROGRESS, result.getStatus());

        assertNull(taskRepository.findTaskById(10L));
        assertEquals(1, taskRepository.findAll().size());

    }
    @Test
    void shouldReturnTask(){
        Task task = new Task(
                3L,
                "cv",
                "cv hazırla",
                TaskStatus.TODO
        );

        taskRepository.addTask(task);

        Task savedTask = taskRepository.findTaskById(3L);

        assertEquals(task,savedTask);

    }

    @Test
    void shouldReturnNullWhenTaskNotFound(){
        Task task = taskRepository.findTaskById(99L);

        assertNull(task);
    }

    @Test
    void shouldReturnAllTasks(){

        Task task1 = new Task(
                1L,
                "oop",
                "oop çalış",
                TaskStatus.TODO
        );
        Task task2 = new Task(
                2L,
                "spring boot",
                "anotasyonları öğren",
                TaskStatus.IN_PROGRESS
        );
        Task task3 = new Task(
                3L,
                "leetcode",
                "algoritma çalış",
                TaskStatus.TODO
        );
        Task task4 = new Task(
                4L,
                "sql",
                "20 sorgu yaz",
                TaskStatus.IN_PROGRESS
        );
        taskRepository.addTask(task1);
        taskRepository.addTask(task2);
        taskRepository.addTask(task3);
        taskRepository.addTask(task4);

        List<Task> taskList = taskRepository.findAll();

        assertNotNull(taskList);

        assertEquals(4, taskList.size());

        assertTrue(taskList.contains(task1));
        assertTrue(taskList.contains(task2));
        assertTrue(taskList.contains(task3));
        assertTrue(taskList.contains(task4));
    }
    @Test
    void shouldReturnTrueWhenDeleteTask(){
        Task task = new Task(4L,"sql","postreSQL konu çalışması yap",TaskStatus.TODO);

        taskRepository.addTask(task);

        boolean isDeleted = taskRepository.deleteTaskById(4L);

        assertTrue(isDeleted);

        assertNull(taskRepository.findTaskById(4L));

    }

    @Test
    void shouldReturnFalseWhenNotExistingTask(){
        boolean isDeleted = taskRepository.deleteTaskById(99L);

        assertFalse(isDeleted);

        assertNull(taskRepository.findTaskById(99L));
    }

    @Test
    void shouldThrowErrorWhenUpdateNotExistingTask(){
        Task task = new Task(6L,"java","Java syntax çalış",TaskStatus.IN_PROGRESS);

        assertThrows(TaskNotFoundException.class,
                () -> taskRepository.updateTask(10L,task));

        assertNull(taskRepository.findTaskById(10L));
    }

    @Test
    void shouldReturnEmptyListWhenRepositoryEmpty(){
        List<Task> taskList = taskRepository.findAll();

        assertNotNull(taskList);
        assertTrue(taskList.isEmpty());

    }

}
