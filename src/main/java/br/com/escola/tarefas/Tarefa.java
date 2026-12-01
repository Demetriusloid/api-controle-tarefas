package br.com.escola.tarefas;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tarefas")
@Getter @Setter @NoArgsConstructor
public class Tarefa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titulo;
    @Column(nullable = false)
    private String responsavel;
    @Column(name = "data_prevista_conclusao", nullable = false)
    private LocalDate dataPrevistaConclusao;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Situacao situacao;

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getResponsavel() { return responsavel; }
    public LocalDate getDataPrevistaConclusao() { return dataPrevistaConclusao; }
    public Situacao getSituacao() { return situacao; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
    public void setDataPrevistaConclusao(LocalDate data) { this.dataPrevistaConclusao = data; }
    public void setSituacao(Situacao situacao) { this.situacao = situacao; }
}
