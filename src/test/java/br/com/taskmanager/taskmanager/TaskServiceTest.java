package br.com.taskmanager.taskmanager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import br.com.taskmanager.taskmanager.dto.Task.TaskUpdate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.taskmanager.taskmanager.dto.Task.TaskCreate;
import br.com.taskmanager.taskmanager.dto.Task.TaskResponse;
import br.com.taskmanager.taskmanager.entity.Task;
import br.com.taskmanager.taskmanager.enuns.Status;
import br.com.taskmanager.taskmanager.exceptions.EntityNotFoundException;
import br.com.taskmanager.taskmanager.repository.TaskRepository;
import br.com.taskmanager.taskmanager.service.TaskService;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task criarTask(Long id, String titulo, String descricao, Status status) {
        Task task = new Task();
        task.setId(id);
        task.setTitle(titulo);
        task.setDescription(descricao);
        task.setStatus(status);
        return task;
    }

    private TaskCreate criarTaskCreate(String titulo, String descricao, Status status, LocalDate dataExpiracao) {
        TaskCreate taskCreate = new TaskCreate();
        taskCreate.setTitle(titulo);
        taskCreate.setDescription(descricao);
        taskCreate.setStatus(status);
        taskCreate.setDateExpired(dataExpiracao);
        return taskCreate;
    }

    @Test
    @DisplayName("Deve retornar uma lista contendo as TaskReponses")
    void deveRetornarTodasAsTarefasComoTaskResponse() {
        Task task1 = criarTask(1L, "Teste1", "Testando o teste 1", Status.PENDENTE);
        Task task2 = criarTask(2L, "Teste2", "Testando o teste 2", Status.PENDENTE);

        when(taskRepository.findAll()).thenReturn(Arrays.asList(task1, task2));

        List<TaskResponse> responses = taskService.getAll();

        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals("Teste1", responses.get(0).getTitle(), "Deve retornar o título da primeira tarefa da lista");
        assertEquals("Teste2", responses.get(1).getTitle(), "Deve retornar o título da segunda tarefa da lista");

        verify(taskRepository).findAll();

    }

    @Test
    @DisplayName("Deve retornar um TaskResponse pelo seu id")
    void deveRetornarTarefaEspecifadaPeloId() {
        Task task1 = criarTask(1L, "Teste1", "Testando o teste 1", Status.PENDENTE);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task1));

        TaskResponse taskResponse = taskService.searchById(1L);

        assertNotNull(taskResponse, "Deve retornar um TaskResponse");
        assertEquals(task1.getId(), taskResponse.getId());
        assertEquals(task1.getTitle(), taskResponse.getTitle());
        assertEquals(task1.getDescription(), taskResponse.getDescription());
        assertEquals(task1.getStatus(), taskResponse.getStatus());

    }

    @Test
    @DisplayName("Deve retornar a exceção de NotFoundException")
    void deveRetornarExceçãoDeNotFound() {

        when(taskRepository.findById(1L)).thenThrow(new EntityNotFoundException("Task não encontrada"));
        assertThrows(EntityNotFoundException.class, () -> taskService.searchById(1L),
                "Deve retoranar a exceção de tarefa não encontrada");

    }

    @Test
    @DisplayName("Deve criar a tarefa e retornar TaskResponse")
    void deveCriarATarefaRetornarTaskResponse() {
        Task task = criarTask(1L, "Teste", "Teste de criação", Status.PENDENTE);

        TaskCreate taskCreate = criarTaskCreate("Teste", "Teste de criação", Status.PENDENTE,
                LocalDate.now().plusDays(7));

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        TaskResponse taskSave = taskService.createTask(taskCreate);

        assertNotNull(taskSave);
        assertEquals(task.getId(), taskSave.getId(), "ID iguais");
        assertEquals(task.getTitle(), taskSave.getTitle());
        assertEquals(task.getDescription(), taskSave.getDescription());
        assertEquals(task.getStatus(), taskSave.getStatus());


    }

    @Test
    @DisplayName("Deve Deletar uma task do banco de dados com sucesso")
    void deveDeletarATaskDoBancoComSucesso() {

        Task task = criarTask(1L, "Teste", "Teste de criação", Status.PENDENTE);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        doNothing().when(taskRepository).delete(any(Task.class));
        taskService.delete(1L);
        verify(taskRepository).findById(1L);
        verify(taskRepository).delete(task);
    }

    @Test
    @DisplayName("Deve retornar a exceção de tarefa não encontrada")
    void deveRetornarExcecao() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> taskService.delete(1L));

        verify(taskRepository, never()).delete(any(Task.class));

    }

    @Test
    @DisplayName("Deve atualizar o status da tarefa e retornar TaskResponse")
    void deveAtualizarOStatusERetornarTaskResponse() {
        Task task = criarTask(1L, "Teste 1", "Descrição do Teste", Status.PENDENTE);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        TaskResponse taskResponse = taskService.updateStatus(1L, Status.CONCLUIDA);
        assertEquals("Teste 1", taskResponse.getTitle());
        assertEquals(Status.CONCLUIDA, taskResponse.getStatus());
        verify(taskRepository).save(task);
    }

    @Test
    @DisplayName("Deve atualizar com sucesso a tarefa e retornar un TaskReponse")
    void deveAtualizarTaskRetornarTaskReposnse() {
        Task task = criarTask(1L, "Teste", "Teste de criação", Status.PENDENTE);
        TaskUpdate taskUpdate = new TaskUpdate("Novo título", "Nova descrição", LocalDate.now().plusDays(20), Status.ANDAMENTO);
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        TaskResponse taskResponse = taskService.update(1L, taskUpdate);
        assertEquals("Novo título", taskResponse.getTitle());
        assertEquals("Nova descrição", taskResponse.getDescription());
        assertEquals(Status.ANDAMENTO, taskResponse.getStatus());
        verify(taskRepository).save(task);
    }

    @Test
    @DisplayName("Deve retornar a exeção de EntityNotFound")
    void deveRetornarExcecaoDeEntityNotFoundUpdate() {
        when(taskRepository.findById(1L)).thenThrow(new EntityNotFoundException("Tarefa não encontrada"));

        assertThrows(EntityNotFoundException.class, () -> taskService.update(1L, new TaskUpdate("Novo título", "Nova descrição", LocalDate.now().plusDays(20), Status.ANDAMENTO)));
    }

    @Test
    @DisplayName("Deve Retornar a exceção de EntityNotFound")
    void deveRetornarExcecaoDeEntityNoFoundUpdateStatus(){
        when(taskRepository.findById(2L)).thenThrow(new EntityNotFoundException("Tarefa Não encontrada"));
        assertThrows(EntityNotFoundException.class, () -> taskService.updateStatus(2L, Status.CONCLUIDA));
        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    @DisplayName("Retornar todas as TaskResponse com o status especificado")
    void deveRetornarTodosPeloStatus() {
        Task task = criarTask(1L, "Teste", "Teste de criação", Status.PENDENTE);
        when(taskRepository.findByStatus(Status.PENDENTE)).thenReturn(List.of(task));

        List<TaskResponse> tasks = taskService.getAllStatus(Status.PENDENTE);
        assertNotNull(tasks);
        assertEquals(1, tasks.size(), "O tamanho da lista deve ser igual a 1");
        assertEquals(task.getTitle(), tasks.get(0).getTitle(), "Os títulos devem ser iguais");

    }

    @Test
    @DisplayName("Deve retornar uma exceção de EntityNotFound")
    void deveRetornarExcecaoEmProcurarPorStatus() {
        when(taskRepository.findByStatus(Status.PENDENTE)).thenThrow(new EntityNotFoundException("Tasks não encontradas"));
        assertThrows(EntityNotFoundException.class, () -> taskService.getAllStatus(Status.PENDENTE));

        verify(taskRepository).findByStatus(Status.PENDENTE);
    }
}
