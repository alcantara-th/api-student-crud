package br.edu.imepac.api_student.repositores;

import br.edu.imepac.api_student.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Interface responsável por fornecer os métodos de acesso ao banco de dados (CRUD)
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
