package br.com.taskmanager.taskmanager.dto.Task;

import java.time.LocalDate;

import br.com.taskmanager.taskmanager.enuns.Status;
import jakarta.validation.constraints.NotBlank;

public class TaskCreate {

    @NotBlank(message = "O título é obrigatório")
    private String title;

    private String description;

    private LocalDate dateExpired;
    
    private Status status;

    public TaskCreate(){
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
