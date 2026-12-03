package com.ozcansude.springbasics.task.model;

public class Task {
    private  Long id;
    private String title;
    private String description;
    private TaskStatus status;

    public Task(Long id,String title,String description, TaskStatus status){
        this.setDescription(description);
        this.setStatus(status);
        this.setId(id);
        this.setTitle(title);
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString(){
        return id + "\n"
                + title + "\n"
                +description + "\n"
                +status;
    }
}
