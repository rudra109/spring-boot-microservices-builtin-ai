package com.controller;

import org.springframework.web.bind.annotation.RestController;

import com.model.dto.EmployeeDto;
import com.service.EmployeeService;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/save")
    public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto savedEmployee = employeeService.saveEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDto employeeDto) {
        EmployeeDto response = employeeService.updateEmployee(id, employeeDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>("employee deleted successfully", HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getSingleEmployee(@PathVariable Long id) {
        EmployeeDto response = employeeService.getSingleEmployee(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<Iterable<EmployeeDto>> getAllEmployees() {
        Iterable<EmployeeDto> response = employeeService.getAllEmployees();
        return new ResponseEntity<>(response, HttpStatus. OK);
    }
    public ResponseEntity<EmployeeDto> getEmployeeByEmail(@RequestParam (required = false) String email, @RequestParam (required = false) String companyName) {
        List<String> missingParameters = new ArrayList<>();
        if(empCode == null|| empCode.trim().isEmpty()) {
            missingParameters.add("empCode");
        }
        if(companyName == null || companyName.trim().isEmpty()) {
            missingParameters.add("companyName");
        }
        if (!missingParameters.isEmpty()) {
            String finalMessage = "missingParameters.stream().collect(Collectors.joining(", "));
        }
        EmployeeDto response = employeeService.getEmployeeByEmail(email);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
