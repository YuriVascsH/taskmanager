package br.com.taskmanager.taskmanager.dto.Task;

import br.com.taskmanager.taskmanager.enuns.Status;
import jakarta.validation.constraints.NotNull;

public class TaskPatch {

    @NotNull(message = "O status é obrigatório")
    private Status status;

    public TaskPatch(Status status) {
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    

}
