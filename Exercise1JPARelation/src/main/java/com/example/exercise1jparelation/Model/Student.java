package com.example.exercise1jparelation.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be null")
    @Column(columnDefinition = "varchar(50) not null")
    private String name;

    @NotNull(message = "Age cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "Major cannot be null")
    @Column(columnDefinition = "varchar(50) not null")
    private String major;

    @ManyToMany
    @JsonIgnore
    private Set<Course> courses;
}
