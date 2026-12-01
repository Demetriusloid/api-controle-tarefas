package br.com.escola.tarefas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record TarefaRequest(
        @NotBlank String titulo,
        @NotBlank String responsavel,
        @NotNull LocalDate dataPrevistaConclusao,
        @NotNull Situacao situacao) {}
