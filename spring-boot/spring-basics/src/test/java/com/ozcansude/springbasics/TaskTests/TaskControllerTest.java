package com.ozcansude.springbasics.TaskTests;


import com.ozcansude.springbasics.task.controller.TaskController;
import com.ozcansude.springbasics.task.dto.TaskRequestDTO;
import com.ozcansude.springbasics.task.dto.TaskResponseDTO;
import com.ozcansude.springbasics.task.exception.TaskNotFoundException;
import com.ozcansude.springbasics.task.model.TaskStatus;
import com.ozcansude.springbasics.task.service.TaskService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
public class TaskControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @Test
    void shouldReturnTaskById() throws Exception {
        TaskResponseDTO response = new TaskResponseDTO(2L,"Spring","Anotasyonları tekrar et",TaskStatus.TODO);

        when(taskService.findById(2L)).thenReturn(response);

        mockMvc.perform(get("/tasks/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2L))
                .andExpect(jsonPath("$.title").value("Spring"))
                .andExpect(jsonPath("$.description").value("Anotasyonları tekrar et"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }

    @Test
    void shouldReturnNotFoundWhenTaskDoesNotExist() throws Exception {
        when(taskService.findById(4L)).thenThrow(new TaskNotFoundException(4L));

        mockMvc.perform(get("/tasks/4"))
                .andExpect(status().isNotFound());
    }
    @Test
    void shouldCreateTask() throws Exception {
        TaskResponseDTO response = new TaskResponseDTO(1L,"Leetcode","Algoritma çalış",TaskStatus.IN_PROGRESS);

        when(taskService.addTask(any(TaskRequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "title" : "Leetcode",
                        "description": "Algoritma çalış"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Leetcode"))
                .andExpect(jsonPath("$.description").value("Algoritma çalış"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));

    }
    @Test
    void shouldReturnBadRequestWhenTitleIsBlank() throws Exception {


        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "title": "",
                        "description" : "expense projesi için sql'de 20 sorgu yaz"
                        }
                        """))
                .andExpect(status().isBadRequest());

        verify(taskService, never())
                .addTask(any(TaskRequestDTO.class));
    }

    @Test
    void shouldDeleteTask() throws Exception{
        when(taskService.deleteById(10L)).thenReturn(true);

        mockMvc.perform(delete("/tasks/10"))
                .andExpect(status().isNoContent());
    }
    @Test
    void shouldReturnNotFoundWhenDeletingMissingTask() throws Exception{

        when(taskService.deleteById(99L)).thenThrow(new TaskNotFoundException(99L));

        mockMvc.perform(delete("/tasks/99"))
                .andExpect(status().isNotFound());
    }
    @Test
    void shouldUpdateTask() throws Exception{

        TaskResponseDTO response = new TaskResponseDTO(5L, "update","updated description", TaskStatus.IN_PROGRESS);

        when(taskService.updateTask(eq(5L),any(TaskRequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/tasks/5")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "title" : "update",
                        "description" : "updated description"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5L))
                .andExpect(jsonPath("$.title").value("update"))
                .andExpect(jsonPath("$.description").value("updated description"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void shouldGetAllTasks() throws Exception {
        TaskResponseDTO dto1 = new TaskResponseDTO(10L,"Java","Java syntax çalış",TaskStatus.IN_PROGRESS);
        TaskResponseDTO dto2 = new TaskResponseDTO(11L,"Data Grip", "Uygulamayı kullanmayı öğren", TaskStatus.IN_PROGRESS);

        List<TaskResponseDTO> dtoList = List.of(dto1,dto2);

        when(taskService.findAll()).thenReturn(dtoList);

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(10L))
                .andExpect(jsonPath("$[0].title").value("Java"))
                .andExpect(jsonPath("$[1].id").value(11L))
                .andExpect(jsonPath("$[1].title").value("Data Grip"));

        verify(taskService).findAll();
    }
    @Test
    void shouldNotUpdateNonExistingTask() throws Exception{

        when(taskService.updateTask(eq(5L),any(TaskRequestDTO.class))).thenThrow(new TaskNotFoundException(5L));

        mockMvc.perform(put("/tasks/5")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                        "title" : "task 1",
                        "description" : "güncellenmiş"
                        }
                        """))
                .andExpect(status().isNotFound());

        verify(taskService).updateTask(eq(5L),any(TaskRequestDTO.class));
    }

    @Test
    void shouldNotUpdateTaskWhenTitleIsBlank() throws Exception {

        mockMvc.perform(put("/tasks/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(
                        """
                        {
                        "title" : "",
                        "description" : "basarisiz"
                        }
                        """
                ))
                .andExpect(status().isBadRequest());
    }

}
