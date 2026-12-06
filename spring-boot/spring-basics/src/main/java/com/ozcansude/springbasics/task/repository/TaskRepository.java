package com.ozcansude.springbasics.task.repository;

import com.ozcansude.springbasics.task.exception.TaskNotFoundException;
import com.ozcansude.springbasics.task.model.Task;
import com.ozcansude.springbasics.task.model.TaskStatus;
import org.springframework.stereotype.Repository;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class TaskRepository {

    private final Map<Long,Task> taskHashMap = new HashMap<>();

    public Task addTask(Task task){
        if(taskHashMap.containsKey(task.getId())){
            throw new IllegalArgumentException("Task ID already exists");
        }
        taskHashMap.put(task.getId(), task);
        return task;
    }
    public boolean deleteTaskById(Long id){
        return taskHashMap.remove(id) != null;
    }
    public Task findTaskById(Long id){
        return taskHashMap.get(id);
    }
    public Task updateTask(Long id, Task newTask){
        if(findTaskById(id) == null){
            throw new TaskNotFoundException("Task not found with ID: "+id );
        }
        newTask.setId(id);
        taskHashMap.put(id, newTask);
        return newTask;
    }

    public  List<Task> findAll(){
        return new ArrayList<>(taskHashMap.values());
    }
    public List<Task> findTasksByStatus(TaskStatus status){

        return taskHashMap
                .values()
                .stream()
                .filter(task -> task.getStatus() == status)
                .toList();
    }
}
