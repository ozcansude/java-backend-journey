package com.ozcansude.springbasics.task.controller;


import com.ozcansude.springbasics.task.dto.TaskRequestDTO;
import com.ozcansude.springbasics.task.dto.TaskResponseDTO;
import com.ozcansude.springbasics.task.model.TaskStatus;
import com.ozcansude.springbasics.task.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping()
    public ResponseEntity<List<TaskResponseDTO>>  getAllTasks(){
        return  ResponseEntity.ok(taskService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTask(@PathVariable("id") Long id){
        TaskResponseDTO responseDTO = taskService.findById(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping()
    public ResponseEntity<TaskResponseDTO> addTask(@Valid @RequestBody TaskRequestDTO requestDTO){

        return ResponseEntity.status(201)
                .body(taskService.addTask(requestDTO));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable("id") Long id,
                                                      @Valid @RequestBody TaskRequestDTO requestDTO){
        return ResponseEntity.ok(taskService.updateTask(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable("id") Long id){
        taskService.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponseDTO> updateStatus(
            @PathVariable("id") Long id,
            @RequestParam("status") TaskStatus status){

        return ResponseEntity.ok(taskService.updateStatus(id, status));
    }
    @GetMapping("/filter/status")
    public ResponseEntity<List<TaskResponseDTO>> getTaskByStatus(@RequestParam(value = "status", required = false) TaskStatus status){
        return ResponseEntity.ok(taskService.getTasksByStatus(status));
    }

}
