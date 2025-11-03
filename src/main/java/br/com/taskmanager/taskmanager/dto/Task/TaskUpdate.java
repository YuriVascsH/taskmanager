package br.com.taskmanager.taskmanager.dto.Task;

import java.time.LocalDate;

import br.com.taskmanager.taskmanager.enuns.Status;
import jakarta.validation.constraints.NotNull;

public class TaskUpdate {

    @NotNull(message = "O título é obrigatória na atualização")
    private String title;

    private String description;

    @NotNull(message = "A data de expiração é obrigatória na atualização")
    private LocalDate dateExpired;

    @NotNull(message = "O status é obrigatório na atualização")
    private Status status;

    public TaskUpdate(String title, String description, LocalDate dateExpired, Status status) {
        this.title = title;
        this.description = description;
        this.dateExpired = dateExpired;
        this.status = status;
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

    public LocalDate getDateExpired() {
        return dateExpired;
    }

    public void setDateExpired(LocalDate dateExpired) {
        this.dateExpired = dateExpired;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

     

}
