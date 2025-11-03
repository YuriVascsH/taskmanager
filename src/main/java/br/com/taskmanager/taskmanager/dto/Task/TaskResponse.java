package br.com.taskmanager.taskmanager.dto.Task;

import java.time.LocalDate;
import java.time.LocalDateTime;

import br.com.taskmanager.taskmanager.entity.Task;
import br.com.taskmanager.taskmanager.enuns.Status;


public class TaskResponse {

    private Long id;

    private String title;

    private String description;

    private LocalDateTime dateCreate;

    private LocalDate dateExpired;

    private Status status;

    public TaskResponse(Task task) {
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.dateCreate = task.getDateCreate();
        this.dateExpired = task.getDateExpired();
        this.status = task.getStatus();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getDateCreate() {
        return dateCreate;
    }

    public LocalDate getDateExpired() {
        return dateExpired;
    }

    public Status getStatus() {
        return status;
    }

}
