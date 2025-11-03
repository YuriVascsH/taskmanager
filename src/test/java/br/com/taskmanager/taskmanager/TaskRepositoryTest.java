package br.com.taskmanager.taskmanager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import br.com.taskmanager.taskmanager.entity.Task;
import br.com.taskmanager.taskmanager.enuns.Status;
import br.com.taskmanager.taskmanager.repository.TaskRepository;

@DataJpaTest
@ActiveProfiles("test")
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void deveEncontrarTarefasPorStatus() {
        Task task = new Task();
        task.setTitle("Estudar JPA");
        task.setDescription("Estudar o módulo de testes no projeto Spring.");
        task.setStatus(Status.PENDENTE);
        task.setDateExpired(LocalDate.now().plusDays(7));

        taskRepository.save(task);
        List<Task> tasks = taskRepository.findByStatus(Status.PENDENTE);

        assertFalse(tasks.isEmpty(), "A lista de tarefas está vazia");
        assertEquals("Estudar JPA", tasks.get(0).getTitle(), "O título deve ser igual");
    }

    @Test
    void deveEncontrarTarefasPendenterComVencimentoProximo() {
        LocalDate hoje = LocalDate.now();
        LocalDate limiteProximo = hoje.plusDays(7);
        LocalDate limiteDistante = hoje.plusDays(30);

        Task taskProxima = new Task();
        taskProxima.setTitle("Tarefa Próxima");
        taskProxima.setDescription("Tarefa próximo ao vencimento");
        taskProxima.setStatus(Status.PENDENTE);
        taskProxima.setDateExpired(limiteProximo.minusDays(2));

        Task taskDistante = new Task();
        taskDistante.setTitle("Tarefa Distante");
        taskDistante.setDescription("Tarefa com o vencimento distante");
        taskDistante.setStatus(Status.PENDENTE);
        taskDistante.setDateExpired(limiteDistante);

        Task taksConcluida = new Task();
        taksConcluida.setTitle("Tarefa Concluída");
        taksConcluida.setDescription("Tarefa já concluída");
        taksConcluida.setStatus(Status.CONCLUIDA);
        taksConcluida.setDateExpired(limiteProximo.minusDays(2));

        taskRepository.saveAll(List.of(taskProxima, taskDistante, taksConcluida));

        List<Task> tasks = taskRepository.findPendingTasksDueSoon(Status.PENDENTE, limiteProximo);

        assertEquals(1, tasks.size(), "Apenas a 'taskProxima' deve ser retornada");
        assertEquals("Tarefa Próxima", tasks.get(0).getTitle(), "O título de retorno deve ser igual ao definido.");

    }
}
