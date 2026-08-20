package com.example.employeeManagementSystemAdvance.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRequestDto {
    private String name;
    private String department;
    private Double salary;
}
