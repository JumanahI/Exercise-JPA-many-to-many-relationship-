package com.example.exercise1jparelation.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Address {

    @Id
    private Integer id;

    @NotEmpty(message = "Area cannot be null")
    @Column(columnDefinition = "varchar(90) not null")
    private String area;

    @NotEmpty(message = "Street cannot be null")
    @Column(columnDefinition = "varchar(90) not null")
    private String street;

    @NotNull(message = "Building number cannot be null")
    @Column(columnDefinition = "int not null")
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher;
}
