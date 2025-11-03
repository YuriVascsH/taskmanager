package br.com.taskmanager.taskmanager.controller;

import org.springframework.web.bind.annotation.RestController;

import br.com.taskmanager.taskmanager.dto.Task.TaskCreate;
import br.com.taskmanager.taskmanager.dto.Task.TaskPatch;
import br.com.taskmanager.taskmanager.dto.Task.TaskResponse;
import br.com.taskmanager.taskmanager.dto.Task.TaskUpdate;
import br.com.taskmanager.taskmanager.enuns.Status;
import br.com.taskmanager.taskmanager.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(path = "api/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Operation(summary = "Busca todas as tarefas cadasatradas", description = "Retorna os detalhes de todas as tarefas cadastradas ou um lista vazia.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Todas as tarefas foram retornadas com sucesso."),
    })
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAll() {
        List<TaskResponse> taskResponses = taskService.getAll();
        return ResponseEntity.ok(taskResponses);
    }

    @Operation(summary = "Busca uma tarefa pelo ID", description = "Retorna os detalhes completos de uma tarefa especificada")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Retorna os detalhes da tarefa especificada pelo ID."),
            @ApiResponse(responseCode = "404", description = "Tarefa não foi encontrada.")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getByID(@PathVariable Long id) {
        TaskResponse taskResponse = taskService.searchById(id);
        return ResponseEntity.ok(taskResponse);
    }

    @Operation(summary = "Busca todas as tarefas pelo status.", description = "Retorna os detalhes de toddas as tarefas cadastradas com o status especificado.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Retorna os detalhes de todas as tarefas cadastradas com status especificado ou uma lista vazia."),
            @ApiResponse(responseCode = "400", description = "O valor status fornecido é inválido."),
    })
    @GetMapping("status/{status}")
    public ResponseEntity<List<TaskResponse>> getAllStatus(@PathVariable Status status) {
        List<TaskResponse> taskResponses = taskService.getAllStatus(status);
        return ResponseEntity.ok(taskResponses);
    }

    @Operation(summary = "Cria uma nova tarefa.", description = "Salva uma nova tarefa no banco de dados. O status inicial é definido automaticamente como PENDENTE pelo Service, ignorando o valor enviado no corpo.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cria uma nova tarefa, adiciona ao banco de dados e retorna TaskResponse para informar que ela foi criada com sucesso."),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos (ex: Título não fornecido).")
    })
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskCreate taskCreate) {
        TaskResponse taskResponse = taskService.createTask(taskCreate);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponse);
    }

    @Operation(summary = "Atualiza uma determinda tarerfa especificada pelo ID", description = "Atualiza os dados de um tarefa especifica e salva no banco de dados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Atualiza o status definido pelo usuário"),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada"),
            @ApiResponse(responseCode = "400", description = "")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody TaskUpdate taskUpdate) {
        TaskResponse taskResponse = taskService.update(id, taskUpdate);
        return ResponseEntity.ok(taskResponse);
    }

    @Operation(summary = "Atualiza o status de uma determinada tarefa.", description = "Altera o status de uma tarefa no banco de dados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = ""),
            @ApiResponse(responseCode = "404", description = "Tarefa não encontrada."),
            @ApiResponse(responseCode = "400", description = "Status inválido ou não fornecido.")
    })
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateStatus(@PathVariable Long id, @Valid @RequestBody TaskPatch taskPatch) {
        TaskResponse taskResponse = taskService.updateStatus(id, taskPatch.getStatus());
        return ResponseEntity.ok(taskResponse);
    }

    @Operation(summary = "Deleta uma tarefa", description = "Deleta uma tarefa do banci de dados pelo id fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "A tarefa foi deletada do banco de dados."),
            @ApiResponse(responseCode = "404", description = "Não foi possível encontrar a tarefa com ID especificado" )
    })
    @DeleteMapping(path = "{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
