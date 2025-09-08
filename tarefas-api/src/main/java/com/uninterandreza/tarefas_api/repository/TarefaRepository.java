package com.uninterandreza.tarefas_api.repository;

import com.uninterandreza.tarefas_api.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository; // Importe JpaRepository [20]
import org.springframework.stereotype.Repository; // Opcional, mas boa prática [28]

@Repository // Indica que esta interface é um repositório gerenciado pelo Spring [28]
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // JpaRepository já fornece métodos CRUD (Create, Read, Update, Delete) básicos
    // para a entidade Tarefa com ID do tipo Long [20].
    // Você pode adicionar métodos personalizados aqui se precisar de consultas mais específicas.
}