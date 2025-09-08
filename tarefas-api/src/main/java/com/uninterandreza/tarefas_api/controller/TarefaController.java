package com.uninterandreza.tarefas_api.controller;

import com.uninterandreza.tarefas_api.model.Tarefa;
import com.uninterandreza.tarefas_api.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired; // Injeção de dependência [29]
import org.springframework.http.HttpStatus; // Códigos de status HTTP
import org.springframework.http.ResponseEntity; // Respostas HTTP personalizadas
import org.springframework.web.bind.annotation.*; // Anotações para Web [30]

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

@RestController // Indica que esta classe é um controlador REST e retorna dados diretamente [31]
@RequestMapping("/api/tarefas") // Define o mapeamento base para todos os endpoints deste controlador [32]
public class TarefaController {

    @Autowired // Injeta uma instância de TarefaRepository automaticamente [29, 31]
    private TarefaRepository tarefaRepository;

    // 1. Criar uma tarefa (POST) [1, 33]
    @PostMapping // Mapeia requisições POST para /api/tarefas [34]
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) { // @RequestBody mapeia o JSON para o objeto Tarefa
        try {
            Tarefa novaTarefa = tarefaRepository.save(tarefa); // Salva a tarefa no banco de dados
            return new ResponseEntity<>(novaTarefa, HttpStatus.CREATED); // Retorna 201 Created com a tarefa criada
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR); // Em caso de erro
        }
    }

    // 2. Consultar todas as tarefas cadastradas (GET) [1, 33]
    @GetMapping // Mapeia requisições GET para /api/tarefas [34]
    public ResponseEntity<List<Tarefa>> listarTodasTarefas() {
        try {
            List<Tarefa> tarefas = tarefaRepository.findAll(); // Busca todas as tarefas
            if (tarefas.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Retorna 204 No Content se não houver tarefas
            }
            return new ResponseEntity<>(tarefas, HttpStatus.OK); // Retorna 200 OK com a lista de tarefas
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 3. Consultar uma tarefa específica pelo ID (GET) [1]
    @GetMapping("/{id}") // Mapeia requisições GET para /api/tarefas/{id} [31, 35]
    public ResponseEntity<Tarefa> buscarTarefaPorId(@PathVariable Long id) { // @PathVariable extrai o ID da URL [36]
        Optional<Tarefa> tarefaData = tarefaRepository.findById(id); // Busca a tarefa por ID

        if (tarefaData.isPresent()) {
            return new ResponseEntity<>(tarefaData.get(), HttpStatus.OK); // Retorna 200 OK com a tarefa encontrada
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Retorna 404 Not Found se não encontrar
        }
    }

    // 4. Atualizar uma tarefa existente (PUT) [2, 37]
    @PutMapping("/{id}") // Mapeia requisições PUT para /api/tarefas/{id} [38]
    public ResponseEntity<Tarefa> atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        Optional<Tarefa> tarefaData = tarefaRepository.findById(id);

        if (tarefaData.isPresent()) {
            Tarefa _tarefa = tarefaData.get();
            _tarefa.setNome(tarefa.getNome());
            _tarefa.setDataEntrega(tarefa.getDataEntrega());
            _tarefa.setResponsavel(tarefa.getResponsavel());
            return new ResponseEntity<>(tarefaRepository.save(_tarefa), HttpStatus.OK); // Retorna 200 OK com a tarefa atualizada
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 5. Remover uma tarefa (DELETE) [2, 37]
    @DeleteMapping("/{id}") // Mapeia requisições DELETE para /api/tarefas/{id} [39]
    public ResponseEntity<HttpStatus> deletarTarefa(@PathVariable Long id) {
        try {
            tarefaRepository.deleteById(id); // Deleta a tarefa por ID
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Retorna 204 No Content após a exclusão
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}