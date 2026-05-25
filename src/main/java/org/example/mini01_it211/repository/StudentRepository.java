package org.example.mini01_it211.repository;

import org.example.mini01_it211.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
