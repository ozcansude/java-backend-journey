package com.ozcansude.springbasics.task.service;

import com.ozcansude.springbasics.task.dto.TaskRequestDTO;
import com.ozcansude.springbasics.task.dto.TaskResponseDTO;
import com.ozcansude.springbasics.task.exception.TaskNotFoundException;
import com.ozcansude.springbasics.task.model.Task;
import com.ozcansude.springbasics.task.model.TaskStatus;
import com.ozcansude.springbasics.task.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final AtomicLong idGenerator = new AtomicLong();

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }
    private TaskResponseDTO toResponseDTO(Task task){
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus());
    }

    public TaskResponseDTO addTask(TaskRequestDTO requestDTO){

        if(requestDTO.title() == null || requestDTO.title().isBlank()){
            throw new IllegalArgumentException("Title cannot be blank");
        }

        Long id = idGenerator.incrementAndGet();

        Task task = new Task(
                id,
                requestDTO.title(),
                requestDTO.description(),
                TaskStatus.TODO
        );

        Task savedTask = taskRepository.addTask(task);

        return toResponseDTO(savedTask);
    }
    public TaskResponseDTO findById(Long id){
        Task task = taskRepository.findTaskById(id);
        if(task == null){
            throw new TaskNotFoundException("Task not found with ID: "+id );
        }
        return toResponseDTO(task);
    }
    public boolean deleteById(Long id){
        boolean deleted = taskRepository.deleteTaskById(id);
        if(!deleted){
            throw new TaskNotFoundException("Task not found with ID: "+id );
        }
        return true;
    }

    public List<TaskResponseDTO> findAll(){
        return taskRepository.findAll()
                .stream()
                .map( task -> toResponseDTO(task))
                .toList();
    }

    public TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO){
        Task existingTask = taskRepository.findTaskById(id);
        if(existingTask == null){
            throw new TaskNotFoundException("Task not found with ID: "+id );
        }
        if (requestDTO.title() == null || requestDTO.title().isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }
        Task newTask = new Task(id, requestDTO.title(), requestDTO.description(),existingTask.getStatus());
        taskRepository.updateTask(id, newTask);
        return toResponseDTO(newTask);
    }
    public TaskResponseDTO updateStatus(Long id, TaskStatus status){
        Task newTask = taskRepository.findTaskById(id);

        if(newTask == null){
            throw new TaskNotFoundException("Task not found with ID: "+id );
        }

        newTask.setStatus(status);

        taskRepository.updateTask(id, newTask);
        return toResponseDTO(newTask);
    }
    public List<TaskResponseDTO> getTasksByStatus(TaskStatus status){
        if (status == null) {
            return findAll();
        }
        return taskRepository.findTasksByStatus(status)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }
}
