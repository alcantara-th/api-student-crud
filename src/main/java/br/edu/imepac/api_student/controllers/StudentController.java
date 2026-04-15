package br.edu.imepac.api_student.controllers;

import br.edu.imepac.api_student.entities.Student;
import br.edu.imepac.api_student.services.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Rota para cadastrar um novo aluno
    @PostMapping
    public ResponseEntity<Student> cadastrarAluno(@RequestBody Student student) {
        Student novoAluno = service.salvar(student);

        // Gera a URI do recurso criado para retornar no cabeçalho da resposta
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novoAluno.getId())
                .toUri();

        return ResponseEntity.created(location).body(novoAluno);
    }

    // Rota para listar todos os alunos
    @GetMapping
    public ResponseEntity<List<Student>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // Rota para buscar um aluno específico pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Rota para atualizar os dados completos de um aluno
    @PutMapping("/{id}")
    public ResponseEntity<Student> atualizarAluno(@PathVariable Long id, @RequestBody Student student) {
        try {
            return ResponseEntity.ok(service.atualizar(id, student));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Rota para atualizar dados parciais de um aluno
    @PatchMapping("/{id}")
    public ResponseEntity<Student> atualizarAlunoParcial(@PathVariable Long id, @RequestBody Student student) {
        try {
            return ResponseEntity.ok(service.atualizarParcial(id, student));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Rota para excluir um aluno do sistema
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAluno(@PathVariable Long id) {
        try {
            service.deletar(id);
            return ResponseEntity.noContent().build(); // Retorna 204 (Sem conteúdo) após deletar
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}