package com.example.exercise1jparelation.Dto;

import com.example.exercise1jparelation.Model.Course;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TeacherDTO {

    private String name ;

    private Course course;

}
