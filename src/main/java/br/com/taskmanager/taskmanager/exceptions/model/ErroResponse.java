package br.com.taskmanager.taskmanager.exceptions.model;

import java.time.LocalDateTime;
import java.util.Map;

public class ErroResponse {

    private LocalDateTime timeStemp;

    private Integer status;

    private String error;

    private String message;

    private String path;

    private Map<String, String> fieldErros;

    public ErroResponse(Integer status, String error, String message, String path) {
        this.timeStemp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public ErroResponse(Integer status, String error, String message, String path,
            Map<String, String> fieldErros) {
        this(status, error, message, path);
        this.timeStemp = LocalDateTime.now();
        this.fieldErros = fieldErros;
    }

    public LocalDateTime getTimeStemp() {
        return timeStemp;
    }

    public void setTimeStemp(LocalDateTime timeStemp) {
        this.timeStemp = timeStemp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

}
