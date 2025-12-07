package com.example.exercise1jparelation.Repository;

import com.example.exercise1jparelation.Model.Course;
import com.example.exercise1jparelation.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course ,Integer> {
    Course findCourseById(Integer id);

    @Query("select c.students from Course c where c.id = ?1")
    List<Student> getStudentByCourseId(Integer id);
}
