package com.ozcansude.springbasics.TaskTests;


import com.ozcansude.springbasics.task.dto.TaskRequestDTO;
import com.ozcansude.springbasics.task.dto.TaskResponseDTO;
import com.ozcansude.springbasics.task.exception.TaskNotFoundException;
import com.ozcansude.springbasics.task.model.Task;
import com.ozcansude.springbasics.task.model.TaskStatus;
import com.ozcansude.springbasics.task.repository.TaskRepository;
import com.ozcansude.springbasics.task.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void shouldAddTask(){
        TaskRequestDTO requestDTO = new TaskRequestDTO("Task","Task mini projesine testler hazırla");

        when(taskRepository.addTask(any(Task.class)))
                .thenAnswer(invocaiton -> invocaiton.getArgument(0));

        TaskResponseDTO result = taskService.addTask(requestDTO);

        assertNotNull(result);

        assertEquals(1L,result.id());
        assertEquals("Task",result.title());
        assertEquals("Task mini projesine testler hazırla",result.description());
        assertEquals(TaskStatus.TODO, result.status());

        verify(taskRepository).addTask(any(Task.class));
    }

    @Test
    void shouldNotAddTaskWhenTitleIsBlank(){
        TaskRequestDTO requestDTO = new TaskRequestDTO("","Anotasyonları tekrar et");

        assertThrows(IllegalArgumentException.class,
                () -> taskService.addTask(requestDTO));

        verify(taskRepository, never()).addTask(any());
    }

    @Test
    void shouldReturnTaskById(){
        Task task = new Task(
                1L,
                "Spring Boot",
                "Anotasyonları tekrar et",
                TaskStatus.TODO
        );

       when(taskRepository.findTaskById(1L))
               .thenReturn(task);

        TaskResponseDTO result = taskService.findById(1L);

        assertEquals("Spring Boot",result.title());
        assertEquals("Anotasyonları tekrar et",result.description());
        assertEquals(1L, result.id());
        assertEquals(TaskStatus.TODO, result.status());

        verify(taskRepository).findTaskById(1L);
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound(){

        when(taskRepository.findTaskById(60L))
                .thenReturn(null);

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.findById(60L));

        verify(taskRepository).findTaskById(60L);
    }




}
