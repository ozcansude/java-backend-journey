package com.ozcansude.springbasics.task.service;

import com.ozcansude.springbasics.task.dto.TaskRequestDTO;
import com.ozcansude.springbasics.task.dto.TaskResponseDTO;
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

    public TaskResponseDTO addTask(TaskRequestDTO requestDTO){
        Long id = idGenerator.getAndIncrement();
        Task task = new Task(
                id,
                requestDTO.title(),
                requestDTO.description(),
                TaskStatus.TODO
        );
        Task savedTask = taskRepository.addTask(task);
        return new TaskResponseDTO(
                savedTask.getId(),
                savedTask.getTitle(),
                savedTask.getDescription(),
                savedTask.getStatus());
    }
    public TaskResponseDTO findById(Long id){
        Task task = taskRepository.findTaskById(id);
        if(task == null){
            throw new IllegalArgumentException("There is no task with id : "+id);
        }
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus());
    }
    public boolean deleteById(Long id){
        Task task = taskRepository.findTaskById(id);
        if(task == null){
            throw new IllegalArgumentException("There is no task with id : "+id);
        }
        return taskRepository.deleteTaskById(id);
    }

    public List<TaskResponseDTO> findAll(){
        return taskRepository.findAll()
                .stream()
                .map( task -> new TaskResponseDTO(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus()
                )).toList();
    }

    public TaskResponseDTO updateTask(Long id, TaskRequestDTO requestDTO){
        if(taskRepository.findTaskById(id) == null){
            throw new IllegalArgumentException("There is no task with id : "+id);
        }
        Task newTask = new Task(id, requestDTO.title(), requestDTO.description(), taskRepository.findTaskById(id).getStatus());
        taskRepository.updateTask(id, newTask);
        return new TaskResponseDTO(
                newTask.getId(),
                newTask.getTitle(),
                newTask.getDescription(),
                newTask.getStatus());
    }
    public TaskResponseDTO updateStatus(Long id, TaskStatus status){
        Task newTask = taskRepository.findTaskById(id);

        if(newTask == null){
            throw new IllegalArgumentException("There is no task with id : "+id);
        }

        newTask.setStatus(status);

        taskRepository.updateTask(id, newTask);
        return new TaskResponseDTO(
                newTask.getId(),
                newTask.getTitle(),
                newTask.getDescription(),
                newTask.getStatus());
    }

}
