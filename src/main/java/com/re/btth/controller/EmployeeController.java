package com.re.btth.controller;

import com.re.btth.dto.EmployeeDto;
import com.re.btth.entity.Employee;
import com.re.btth.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees")
@Slf4j
public class EmployeeController {
    private final EmployeeService service;

    @GetMapping("")
    public ResponseEntity<List<Employee>> getAll() {
        log.info("GET /api/employees called");
        return ResponseEntity.ok(service.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        log.info("GET /api/employees/{} called", id);
        Employee found = service.getEmployeeById(id);

        if (found != null) {
            return ResponseEntity.ok(found);
        }
        log.warn("Get Employee not found with id: {}", id);
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody EmployeeDto dto) {
        log.info("POST /api/employees called");
        Employee newEmp = service.createEmployee(dto);

        if (newEmp != null) {
            URI location = URI.create("/api/employees/" + newEmp.getId());
            return ResponseEntity.created(location).body(newEmp);
        }
        log.warn("Employee post fail with param: {}", dto);
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody EmployeeDto dto) {
        log.info("PUT /api/employees/{} called", id);
        Employee updated = service.updateEmployee(id, dto);

        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        log.warn("Put Employee not found with id: {}", id);
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        log.info("/DELETE /api/employees/{} called", id);
        if (service.existedById(id)) {
            service.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        }
        log.warn("Delete Employee not found with id: {}", id);
        return ResponseEntity.notFound().build();
    }
}
