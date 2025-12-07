package com.example.exercise1jparelation.Dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    private Integer teacher_id;

    @NotEmpty(message = "Area number cannot be null")
    private String area;

    @NotEmpty(message = "Street number cannot be null")
    private String street;

    @NotNull(message = "Building number cannot be null")
    private Integer buildingNumber;



}
