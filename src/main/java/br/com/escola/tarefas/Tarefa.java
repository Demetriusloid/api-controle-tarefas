package br.com.escola.tarefas;

import java.time.LocalDate;
import java.util.UUID;

public record Tarefa(UUID id, String titulo, String responsavel,
                    LocalDate dataPrevistaConclusao, Situacao situacao) {}
