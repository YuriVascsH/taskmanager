package br.com.taskmanager.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.taskmanager.taskmanager.entity.Task;

import java.time.LocalDate;
import java.util.List;
import br.com.taskmanager.taskmanager.enuns.Status;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(Status status);

    @Query("SELECT t FROM Task t WHERE t.status = :status AND t.dateExpired <= :dateLimit")
    List<Task> findPendingTasksDueSoon(@Param("status") Status status, @Param("dateLimit") LocalDate dateLimit);
}