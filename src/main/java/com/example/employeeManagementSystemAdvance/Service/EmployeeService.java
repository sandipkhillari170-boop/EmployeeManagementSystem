package com.example.employeeManagementSystemAdvance.Service;

import com.example.employeeManagementSystemAdvance.DTO.CreateResponseDto;
import com.example.employeeManagementSystemAdvance.DTO.UpdateRequestDto;
import com.example.employeeManagementSystemAdvance.DTO.UpdateResponseDto;
import com.example.employeeManagementSystemAdvance.Entity.Employee;
import com.example.employeeManagementSystemAdvance.Exception.DuplicateExceptionHandler;
import com.example.employeeManagementSystemAdvance.Exception.ResourceNotFoundException;
import com.example.employeeManagementSystemAdvance.Repository.EmployeeRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public CreateResponseDto createE(CreateResponseDto createResponseDto) {
        if(employeeRepository.existsByEmail(createResponseDto.getEmail())){
            throw new DuplicateExceptionHandler("Empployee with email " + createResponseDto.getEmail() +"is already exist");
        }
         Employee employee = mapToEntity(createResponseDto);           // convert in Entity
         employee.setCreateAt(String.valueOf(LocalDateTime.now()));
         employee.setUpdateAt(String.valueOf(LocalDateTime.now()));

         Employee employeeResp = employeeRepository.save(employee);     // for perform this operation

         return mapToDTO(employeeResp);                                 // again convert DTO

    }

    public CreateResponseDto getE(Long id) {
        Employee employee =
                employeeRepository.findById(id).
                orElseThrow(()-> new ResourceNotFoundException("\"Employee with \" +id+ \"is not found\""));
        return mapToDTO(employee);
    }

    public List<CreateResponseDto> getAllE() {
        List<Employee> employees =employeeRepository.findAll();
        List<CreateResponseDto> DtoList = new ArrayList<>();              // to store the List of body in ArrayList
        for(Employee employee : employees){           // jab tk employee hai
            CreateResponseDto dto = mapToDTO(employee);  // use conver karo DTO me and
            DtoList.add(dto);                               // Array me add karo

        }
        return DtoList;                               // return kardo

    }

    public CreateResponseDto updateE(Long id, UpdateRequestDto employee) {
        Employee employeeResp = employeeRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("\"Employee with \" +id+ \"is not found\""));
        employeeResp.setName(employee.getName());
        employeeResp.setSalary(employee.getSalary());
        employeeResp.setDepartment(employee.getDepartment());
//      employeeResp.setEmail(employee.getEmail());     // email can not be change cause i not define email in updateRequstDto class

        Employee employee1 = employeeRepository.save(employeeResp);

        return UpdatemapToDTO(employee1);


    }

    public ResponseEntity<Employee> deleteE(Long id) {
        Employee employeeRes =
                employeeRepository.findById(id)
                .orElseThrow(()-> new  ResourceNotFoundException("\"Employee with \" +id+ \"is not found\""));
        return ResponseEntity.ok(employeeRes);
    }
    public ResponseEntity<Employee> patchE(Long id){
        Employee employeeRes = employeeRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("\"Employee with \" +id+ \"is not found\""));
            employeeRes.setIsActive(false);
            Employee saveToEmployee = employeeRepository.save(employeeRes);
            return ResponseEntity.ok(saveToEmployee);
    }

    private Employee mapToEntity(CreateResponseDto createResponseDto) {
        Employee employee = new Employee();
        employee.setName(createResponseDto.getName());  // manje CreateResponseDto properties  get kelya an Entity madhe set kelya
        employee.setId(createResponseDto.getId());
        employee.setSalary(createResponseDto.getSalary());
        employee.setDepartment(createResponseDto.getDepartment());
        employee.setEmail(createResponseDto.getEmail());
        employee.setCreateAt(createResponseDto.getCreateAt());
        employee.setUpdateAt(createResponseDto.getUpdateAt());
        employee.setIsActive(createResponseDto.getIsActive());

        return employee;

    }
    private CreateResponseDto mapToDTO(Employee employeeResp) {
        CreateResponseDto createResponseDto = new CreateResponseDto(); // Entity chya properties get kelya an DTO madhe set kelya
        createResponseDto.setName(employeeResp.getName());
        createResponseDto.setId(employeeResp.getId());
        createResponseDto.setDepartment(employeeResp.getDepartment());
        createResponseDto.setEmail(employeeResp.getEmail());
        createResponseDto.setCreateAt(employeeResp.getCreateAt());
        createResponseDto.setUpdateAt(employeeResp.getUpdateAt());
        createResponseDto.setIsActive(employeeResp.getIsActive());


        return createResponseDto;
    }
    private CreateResponseDto UpdatemapToDTO(Employee employeeResp) {
        CreateResponseDto createResponseDto = new CreateResponseDto(); // Entity chya properties get kelya an DTO madhe set kelya
        createResponseDto.setName(employeeResp.getName());
        createResponseDto.setId(employeeResp.getId());
        createResponseDto.setDepartment(employeeResp.getDepartment());
        createResponseDto.setEmail(employeeResp.getEmail());
        createResponseDto.setUpdateAt(employeeResp.getUpdateAt());
        createResponseDto.setIsActive(employeeResp.getIsActive());


        return createResponseDto;
    }

}

