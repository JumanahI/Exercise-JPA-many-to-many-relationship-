package com.example.exercise1jparelation.Controller;

import com.example.exercise1jparelation.Api.ApiResponse;
import com.example.exercise1jparelation.Model.Student;
import com.example.exercise1jparelation.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student){
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Integer id , @RequestBody @Valid Student student){
        studentService.updateStudent(id, student);
        return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
    }

    @PutMapping("/assign-course-student/{courseId}/{studentId}")
    public ResponseEntity<?> assignStudentToCourse(@PathVariable Integer courseId,@PathVariable Integer studentId){
        studentService.assignStudentToCourse(courseId, studentId);
        return ResponseEntity.status(200).body(new ApiResponse("Course assigned to student successfully"));
    }

    @PutMapping("/change-major/{id}/{major}")
    public ResponseEntity<?> changeMajor(@PathVariable Integer id,@PathVariable String major){
        studentService.changeMajor(id, major);
        return ResponseEntity.status(200).body(new ApiResponse("Major changed successfully"));
    }
}
