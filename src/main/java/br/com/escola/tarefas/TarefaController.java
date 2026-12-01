package br.com.escola.tarefas;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    private final TarefaService service;
    public TarefaController(TarefaService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Tarefa criar(@Valid @RequestBody TarefaRequest request) { return service.criar(request); }
    @GetMapping
    public List<Tarefa> listar() { return service.listar(); }
    @GetMapping("/{id}")
    public Tarefa buscar(@PathVariable Long id) { return service.buscar(id); }
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @Valid @RequestBody TarefaRequest request) { return service.atualizar(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) { service.excluir(id); }
}
