package com.example.employeeManagementSystemAdvance.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateRequstDto {
    private String name;
    private String department;
    private Double salary;
    private String email;

}
