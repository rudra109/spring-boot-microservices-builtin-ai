package com.service.service.impl;

import com.model.dto.EmployeeDto;
import com.model.dto.entity.Employee;
import com.repository.EmployeeRepository;
import com.service.EmployeeService;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this(employeeRepository, new ModelMapper());
    }

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        if (employeeDto == null) {
            throw new IllegalArgumentException("Employee data is required");
        }
        if (employeeDto.getId() != null) {
            throw new IllegalArgumentException("Employee already exists");
        }

        Employee entity = toEntity(employeeDto);
        Employee savedEntity = employeeRepository.save(entity);
        return toDto(savedEntity);
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        if (id == null || employeeDto == null) {
            throw new BadRequestException("Please provide employee id", HttpStatus.BAD_REQUEST);
        }
        if (!Objects.equals(id, employeeDto.getId())) {
            throw new BadRequestException("Employee id mismatch", HttpStatus.BAD_REQUEST);
        }

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id, HttpStatus.NOT_FOUND));

        existingEmployee.setEmpName(employeeDto.getEmpName());
        existingEmployee.setEmpEmail(employeeDto.getEmpEmail());
        existingEmployee.setEmpCode(employeeDto.getEmpCode());
        existingEmployee.setCompanyName(employeeDto.getCompanyName());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        return toDto(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Please provide employee id");
        }
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + id));
        employeeRepository.delete(employee);
    }

    @Override
    public EmployeeDto getSingleEmployee(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Please provide employee id");
        }
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + id));
        return toDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private EmployeeDto toDto(Employee employee) {
        return modelMapper.map(employee, EmployeeDto.class);
    }

    private Employee toEntity(EmployeeDto employeeDto) {
        return modelMapper.map(employeeDto, Employee.class);
    }
}