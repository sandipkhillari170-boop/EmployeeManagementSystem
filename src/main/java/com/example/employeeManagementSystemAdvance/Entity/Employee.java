package com.example.employeeManagementSystemAdvance.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Negative;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name ="employee2")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotBlank(message = "id can not be Empty")
    private Long id;
    @NotBlank(message = "Not valid")
    private String name;
    private String department;
    @Negative(message = "salary is not valid ")
    private Double salary;
    @Email(message = "Email format is wrong")
    private String email;
    private Boolean isActive = true;
    private String CreateAt;
    private String UpdateAt;

}