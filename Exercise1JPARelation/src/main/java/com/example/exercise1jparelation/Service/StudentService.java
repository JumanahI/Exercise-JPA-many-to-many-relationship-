package com.example.exercise1jparelation.Service;

import com.example.exercise1jparelation.Api.ApiException;
import com.example.exercise1jparelation.Model.Course;
import com.example.exercise1jparelation.Model.Student;
import com.example.exercise1jparelation.Repository.CourseRepository;
import com.example.exercise1jparelation.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public void addStudent(Student student){
        studentRepository.save(student);
    }

    public void updateStudent(Integer id, Student student){
        Student oldStudent = studentRepository.findStudentById(id);
        if(oldStudent == null){
            throw new ApiException("Student not found");
        }
        oldStudent.setName(student.getName());
        oldStudent.setAge(student.getAge());
        oldStudent.setMajor(student.getMajor());
        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student student = studentRepository.findStudentById(id);
        if(student == null){
            throw new ApiException("Student not found ");
        }
        studentRepository.delete(student);
    }

    public void assignStudentToCourse(Integer courseId,Integer studentId){
        Student student = studentRepository.findStudentById(studentId);
        Course course = courseRepository.findCourseById(courseId);
        if(student == null || course == null){
            throw new ApiException("Student or Course not found");
        }
        course.getStudents().add(student);
        student.getCourses().add(course);
        courseRepository.save(course);
        studentRepository.save(student);
    }

    public void changeMajor(Integer id, String major){
        Student student = studentRepository.findStudentById(id);
        if (student == null) {
            throw new ApiException("Student not found");
        }
        student.setMajor(major);
        student.getCourses().clear();
        studentRepository.save(student);
    }
}
