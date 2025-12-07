package com.example.exercise1jparelation.Controller;

import com.example.exercise1jparelation.Api.ApiResponse;
import com.example.exercise1jparelation.Model.Course;
import com.example.exercise1jparelation.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses(){
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course){
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/assign-course-to-teacher/{teacherId}/{courseId}")
    public ResponseEntity<?> assignTeacherToCourse(@PathVariable Integer teacherId , @PathVariable Integer courseId){
        courseService.assignTeacherToCourse(teacherId, courseId);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher assigned to course successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Integer id , @RequestBody @Valid Course course){
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
    }

    @GetMapping("/get-teacher-name-by-courseId/{courseId}")
    public ResponseEntity<?> getTeacherByCourseId(@PathVariable Integer courseId){
        return ResponseEntity.status(200).body(courseService.getTeacherByCourseId(courseId));
    }

    @GetMapping("get-student-by-courseId/{courseId}")
    public ResponseEntity<?> getStudentByCourseId(@PathVariable Integer courseId){
        return ResponseEntity.status(200).body(courseService.getStudentByCourseId(courseId));
    }
}
