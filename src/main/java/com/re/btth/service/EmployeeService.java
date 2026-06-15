package com.re.btth.service;

import com.re.btth.dto.EmployeeDto;
import com.re.btth.entity.Employee;
import com.re.btth.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee createEmployee(EmployeeDto employee) {
        Employee newEmp = Employee.builder()
                .department(employee.getDepartment())
                .fullName(employee.getFullName())
                .salary(employee.getSalary())
                .build();
        return repository.save(newEmp);
    }

    public Employee updateEmployee(Long id, EmployeeDto dto) {
        Employee existingEmployee = repository.findById(id).orElse(null);
        if (existingEmployee != null) {
            existingEmployee.setFullName(dto.getFullName());
            existingEmployee.setDepartment(dto.getDepartment());
            existingEmployee.setSalary(dto.getSalary());
            return repository.save(existingEmployee);
        }
        return null;
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    public boolean existedById(Long id) {
        return repository.existsById(id);
    }
}
