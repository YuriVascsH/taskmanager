package br.com.taskmanager.taskmanager.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import br.com.taskmanager.taskmanager.enuns.Status;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarefas")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", unique = true, length = 80, nullable = false)
    private String title;

    @Column(name = "descrição", columnDefinition = "TEXT")
    private String description;

    @Column(name = "data_de_criacao", nullable = false)
    private LocalDateTime dateCreate;

    @Column(name = "data_de_expiracao")
    private LocalDate dateExpired;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    public Task() {
    }

    public Task(String title, String description, LocalDate dateExpired, Status status) {
        this.title = title;
        this.description = description;
        this.dateExpired = dateExpired;
        this.status = status;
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

    public LocalDateTime getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(LocalDateTime dateCreate) {
        this.dateCreate = dateCreate;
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

    @PrePersist
    public void PrePersist() {
        dateCreate = LocalDateTime.now();
    }

}
