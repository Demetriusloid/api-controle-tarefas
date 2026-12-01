package br.com.escola.tarefas;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TarefaService {
    private final TarefaRepository repository;
    public TarefaService(TarefaRepository repository) { this.repository = repository; }

    public List<Tarefa> listar() { return repository.findAll(); }
    public Tarefa buscar(Long id) { return repository.findById(id).orElseThrow(() -> naoEncontrada()); }
    public Tarefa criar(TarefaRequest request) { return repository.save(mapear(new Tarefa(), request)); }
    public Tarefa atualizar(Long id, TarefaRequest request) {
        Tarefa tarefa = buscar(id);
        return repository.save(mapear(tarefa, request));
    }
    public void excluir(Long id) { repository.delete(buscar(id)); }
    private Tarefa mapear(Tarefa tarefa, TarefaRequest request) {
        tarefa.setTitulo(request.titulo().trim());
        tarefa.setResponsavel(request.responsavel().trim());
        tarefa.setDataPrevistaConclusao(request.dataPrevistaConclusao());
        tarefa.setSituacao(request.situacao());
        return tarefa;
    }
    private ResponseStatusException naoEncontrada() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada");
    }
}
