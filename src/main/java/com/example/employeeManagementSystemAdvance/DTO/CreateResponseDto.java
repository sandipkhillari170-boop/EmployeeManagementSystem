package com.example.employeeManagementSystemAdvance.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateResponseDto {

    private String name;
    private Long id;
    private String department;
    private String email;
    private Double salary;
    private Boolean isActive = true;
    private String CreateAt;
    private String UpdateAt;
}
