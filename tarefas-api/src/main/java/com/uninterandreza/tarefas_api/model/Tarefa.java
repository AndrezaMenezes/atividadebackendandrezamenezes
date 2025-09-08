package com.uninterandreza.tarefas_api.model;

import jakarta.persistence.*; // Importe do pacote javax.persistence para JPA
import java.io.Serializable; // Importe Serializable para persistência [22]
import java.time.LocalDate; // Para data de entrega

@Entity // Indica que esta classe é uma entidade JPA e será mapeada para uma tabela no BD [23]
@Table(name = "tarefas") // Define o nome da tabela no banco de dados [24]
public class Tarefa implements Serializable { // Implementa Serializable para persistência [22]

    @Id // Marca o campo como chave primária [25]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Estratégia de geração de ID (auto-incremento) [25]
    private Long id;

    @Column(name = "nome_tarefa", nullable = false, length = 100) // Nome da coluna, não nulo, e tamanho máximo [26]
    private String nome;

    @Column(name = "data_entrega", nullable = false)
    private LocalDate dataEntrega; // Usar LocalDate para representar a data sem informações de tempo

    @Column(name = "responsavel", nullable = false, length = 100)
    private String responsavel;

    // Construtor padrão (necessário para JPA)
    public Tarefa() {
    }

    // Construtor com todos os campos (útil para criar objetos)
    public Tarefa(String nome, LocalDate dataEntrega, String responsavel) {
        this.nome = nome;
        this.dataEntrega = dataEntrega;
        this.responsavel = responsavel;
    }

    // Métodos Getters e Setters (essenciais para acessar e modificar os atributos)
    // Se estiver usando Lombok, pode adicionar @Getter e @Setter no topo da classe para gerar automaticamente.
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    @Override
    public String toString() { // Sobrescrever toString para melhor visualização [27]
        return "Tarefa{" +
               "id=" + id +
               ", nome='" + nome + '\'' +
               ", dataEntrega=" + dataEntrega +
               ", responsavel='" + responsavel + '\'' +
               '}';
    }
}