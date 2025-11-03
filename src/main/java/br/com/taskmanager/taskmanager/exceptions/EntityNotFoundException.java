package br.com.taskmanager.taskmanager.exceptions;

import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus()
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message){
        super(message);
    }

}
