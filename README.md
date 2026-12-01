# API de Controle de Tarefas

API RESTful em Java 17 com Spring Boot para gerenciar tarefas de uma equipe.

## Executar

Requisitos: JDK 17+ e Maven.

```bash
mvn spring-boot:run
```

A API inicia em `http://localhost:8080`.

## Campos

Todos os campos são obrigatórios:

- `titulo`: título da tarefa.
- `responsavel`: nome do responsável.
- `dataPrevistaConclusao`: data prevista no formato `AAAA-MM-DD`.
- `situacao`: `PENDENTE`, `EM_ANDAMENTO` ou `CONCLUIDA`.

## Rotas

| Método | Rota | Ação |
| --- | --- | --- |
| `POST` | `/tarefas` | Cadastra (`201`) |
| `GET` | `/tarefas` | Lista; aceita filtro `?situacao=PENDENTE` |
| `GET` | `/tarefas/{id}` | Consulta pelo UUID |
| `PUT` | `/tarefas/{id}` | Substitui os campos |
| `DELETE` | `/tarefas/{id}` | Exclui (`204`) |

Exemplo de cadastro:

```json
{
  "titulo": "Preparar relatório",
  "responsavel": "Ana Silva",
  "dataPrevistaConclusao": "2026-12-15",
  "situacao": "PENDENTE"
}
```

Os dados são mantidos em memória e reiniciados ao encerrar a aplicação. Identificadores inexistentes retornam `404`; dados inválidos retornam `400`.
