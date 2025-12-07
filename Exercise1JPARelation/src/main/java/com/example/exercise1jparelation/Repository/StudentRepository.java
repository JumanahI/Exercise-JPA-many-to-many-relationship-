package com.example.exercise1jparelation.Repository;

import com.example.exercise1jparelation.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findStudentById(Integer id);
}
