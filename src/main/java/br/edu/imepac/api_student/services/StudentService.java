package br.edu.imepac.api_student.services;

import br.edu.imepac.api_student.entities.Student;
import br.edu.imepac.api_student.repositores.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Salva um novo aluno no banco de dados
    public Student salvar(Student student) {
        return repository.save(student);
    }

    // Retorna a lista de todos os alunos cadastrados
    public List<Student> listarTodos() {
        return repository.findAll();
    }

    // Busca um aluno pelo ID. Lança uma exceção caso não seja encontrado.
    public Student buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    // Atualiza todos os dados de um aluno existente
    public Student atualizar(Long id, Student dadosAtualizados) {
        Student alunoExistente = buscarPorId(id);
        alunoExistente.setNome(dadosAtualizados.getNome());
        alunoExistente.setEmail(dadosAtualizados.getEmail());
        return repository.save(alunoExistente);
    }

    // Atualiza apenas os campos que foram enviados na requisição
    public Student atualizarParcial(Long id, Student dadosParciais) {
        Student alunoExistente = buscarPorId(id);

        if (dadosParciais.getNome() != null && !dadosParciais.getNome().isBlank()) {
            alunoExistente.setNome(dadosParciais.getNome());
        }

        if (dadosParciais.getEmail() != null && !dadosParciais.getEmail().isBlank()) {
            alunoExistente.setEmail(dadosParciais.getEmail());
        }

        return repository.save(alunoExistente);
    }

    // Verifica se o aluno existe e o exclui do banco de dados
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado");
        }
        repository.deleteById(id);
    }
}