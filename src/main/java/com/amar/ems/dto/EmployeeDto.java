package com.amar.ems.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {

    private Long id;

    @NotBlank(message = "First Name should not be blank")
    private String firstName;

    @NotBlank(message = "Last Name should not be blank")
    private String lastName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email should not be blank")
    private String email;

    @NotBlank(message = "Phone should not be blank")
    private String phone;

    @NotBlank(message = "Department should not be blank")
    private String department;

    @NotBlank(message = "Designation should not be blank")
    private String designation;

    @NotNull(message = "Salary should not be null")
    private Double salary;

    private String photo;

    private String photoUrl;
}