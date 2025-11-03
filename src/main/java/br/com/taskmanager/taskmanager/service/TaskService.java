package br.com.taskmanager.taskmanager.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.taskmanager.taskmanager.dto.Task.TaskCreate;
import br.com.taskmanager.taskmanager.dto.Task.TaskResponse;
import br.com.taskmanager.taskmanager.dto.Task.TaskUpdate;
import br.com.taskmanager.taskmanager.entity.Task;
import br.com.taskmanager.taskmanager.enuns.Status;
import br.com.taskmanager.taskmanager.repository.TaskRepository;
import br.com.taskmanager.taskmanager.exceptions.EntityNotFoundException;
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<TaskResponse> getAll() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(task -> new TaskResponse(task)).toList();
    }

    public TaskResponse searchById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));
        return new TaskResponse(task);
    }

    public TaskResponse createTask(TaskCreate taskCreate) {
        Task task = new Task();
        task.setTitle(taskCreate.getTitle());
        task.setDescription(taskCreate.getDescription());
        task.setDateExpired(taskCreate.getDateExpired());
        task.setStatus(Status.PENDENTE);

        Task taskSave = taskRepository.save(task);
        return new TaskResponse(taskSave);

    }

    public void delete(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));
        taskRepository.delete(task);
    }

    public TaskResponse update(Long id, TaskUpdate taskUpdate) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));
        task.setTitle(taskUpdate.getTitle());
        task.setDescription(taskUpdate.getDescription());
        task.setDateExpired(taskUpdate.getDateExpired());
        task.setStatus(taskUpdate.getStatus());
        Task taskSave = taskRepository.save(task);
        return new TaskResponse(taskSave);
    }

    public TaskResponse updateStatus(Long id,  Status status) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));
        task.setStatus(status);
        Task taskSave = taskRepository.save(task);
        return new TaskResponse(taskSave);
    }

    public List<TaskResponse> getAllStatus(Status staus) {
        List<Task> tasks = taskRepository.findByStatus(staus);
        return tasks.stream().map(task -> new TaskResponse(task)).toList();
    }
    
}
