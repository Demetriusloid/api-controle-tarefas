package br.com.escola.tarefas;

import jakarta.validation.Valid;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private final ConcurrentMap<UUID, Tarefa> tarefas = new ConcurrentHashMap<>();

    @GetMapping
    public List<Tarefa> listar(@RequestParam(required = false) Situacao situacao) {
        return tarefas.values().stream()
                .filter(t -> situacao == null || t.situacao() == situacao)
                .sorted(Comparator.comparing(Tarefa::id)).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarefa criar(@Valid @RequestBody TarefaRequest request) {
        Tarefa tarefa = converter(UUID.randomUUID(), request);
        tarefas.put(tarefa.id(), tarefa);
        return tarefa;
    }

    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable UUID id) { return buscarExistente(id); }

    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable UUID id, @Valid @RequestBody TarefaRequest request) {
        buscarExistente(id);
        Tarefa tarefa = converter(id, request);
        tarefas.put(id, tarefa);
        return tarefa;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable UUID id) {
        if (tarefas.remove(id) == null) throw naoEncontrada();
    }

    private Tarefa buscarExistente(UUID id) {
        Tarefa tarefa = tarefas.get(id);
        if (tarefa == null) throw naoEncontrada();
        return tarefa;
    }

    private Tarefa converter(UUID id, TarefaRequest r) {
        return new Tarefa(id, r.titulo().trim(), r.responsavel().trim(), r.dataPrevistaConclusao(), r.situacao());
    }

    private ResponseStatusException naoEncontrada() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada");
    }
}
