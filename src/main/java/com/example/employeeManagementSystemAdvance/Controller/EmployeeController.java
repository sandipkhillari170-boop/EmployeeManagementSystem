package com.example.employeeManagementSystemAdvance.Controller;

import com.example.employeeManagementSystemAdvance.DTO.CreateResponseDto;
import com.example.employeeManagementSystemAdvance.DTO.UpdateRequestDto;
import com.example.employeeManagementSystemAdvance.DTO.UpdateResponseDto;
import com.example.employeeManagementSystemAdvance.Entity.Employee;
import com.example.employeeManagementSystemAdvance.Service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @PostMapping
    public ResponseEntity<CreateResponseDto> createEmployee(@RequestBody CreateResponseDto createResponseDto){
        CreateResponseDto employeeRes = employeeService.createE(createResponseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeRes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateResponseDto> getEmployee(@PathVariable Long id){
        CreateResponseDto employeeRes = employeeService.getE(id);
            return ResponseEntity.ok(employeeRes);
    }

    @GetMapping
    public ResponseEntity<List<CreateResponseDto>> getAllEmployee(){
        List<CreateResponseDto> employeeRes = employeeService.getAllE();
        return ResponseEntity.ok(employeeRes);

    }
    @PutMapping("/{id}")
    public ResponseEntity<CreateResponseDto> updateEmployee(@PathVariable Long id, @RequestBody UpdateRequestDto employee){
        CreateResponseDto employeeResp = employeeService.updateE(id, employee);
        return ResponseEntity.ok(employeeResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Employee> deleteEmployee(@PathVariable Long id){
         return employeeService.deleteE(id);
    }

    @PatchMapping("/{id}")
    public  Employee sotfDeleteEmployee(@PathVariable Long id){
        return employeeService.patchE(id).getBody();
//        ResponseEntity<Employee> employeeRes = employeeService.patchE(id);
//        return employeeRes;

//        return ResponseEntity.ok(employeeRes);
    }

}
