package com.example.employeeManagementSystemAdvance.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateResponseDto {
    private String name;
    private Long id;
    private String department;
    private String email;
    private Boolean isActive = true;
    private String UpdateAt;
}
