package com.example.exercise1jparelation.Service;

import com.example.exercise1jparelation.Api.ApiException;
import com.example.exercise1jparelation.Dto.TeacherDTO;
import com.example.exercise1jparelation.Model.Course;
import com.example.exercise1jparelation.Model.Student;
import com.example.exercise1jparelation.Model.Teacher;
import com.example.exercise1jparelation.Repository.CourseRepository;
import com.example.exercise1jparelation.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<Course> getCourses(){
        return courseRepository.findAll();
    }

    public void addCourse(Course course){
        courseRepository.save(course);
    }

    public void assignTeacherToCourse(Integer teacherId , Integer courseId){
        Teacher teacher = teacherRepository.findTeacherById(teacherId);
        Course course = courseRepository.findCourseById(courseId);
        if(teacher == null || course == null){
            throw new ApiException("assign failed teacher or course is null");
        }
        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void updateCourse(Integer id , Course course){
        Course oldCourse = courseRepository.findCourseById(id);
        if(oldCourse == null ){
            throw new ApiException("Course not found");
        }
        oldCourse.setName(course.getName());
        courseRepository.save(oldCourse);
    }

    public void deleteCourse(Integer id){
        Course course = courseRepository.findCourseById(id);
        if(course == null){
            throw new ApiException("Course not found");
        }
        courseRepository.delete(course);
    }

    //-----------------------extra endpoint----------------------

    public TeacherDTO getTeacherByCourseId(Integer courseId){
        Course course = courseRepository.findCourseById(courseId);
        if(course == null){
            throw new ApiException("Course not found");
        }
        TeacherDTO teacherDTO = new TeacherDTO(course.getTeacher().getName(),course);
        return teacherDTO;
    }

    public List<Student> getStudentByCourseId(Integer courseId){
        List<Student> students =  courseRepository.getStudentByCourseId(courseId);
        if(students.isEmpty()){
            throw new ApiException("There is no student with the given course ID");
        }
        return students;
    }
}
