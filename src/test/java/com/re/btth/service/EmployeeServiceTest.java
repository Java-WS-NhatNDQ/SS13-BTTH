package com.re.btth.service;

import com.re.btth.dto.EmployeeDto;
import com.re.btth.entity.Employee;
import com.re.btth.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void getAllEmployees_ReturnList() {
        when(repository.findAll()).thenReturn(List.of(
                new Employee(1L, "Nguyen Van A", "IT", 1000.0)
        ));

        List<Employee> result = service.getAllEmployees();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    void getById_Found() {
        Employee emp = new Employee(1L, "Nguyen Van A", "IT", 1000.0);
        when(repository.findById(1L)).thenReturn(Optional.of(emp));

        Employee result = service.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Nguyen Van A", result.getFullName());
    }

    @Test
    void getById_NotFound_ThrowException() {
        when(repository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.getEmployeeById(1L));
    }

    @Test
    void addEmployee_Success() {
        EmployeeDto dto = new EmployeeDto("Nguyen Van A", "IT", 1000.0);
        Employee saved = new Employee(1L, "Nguyen Van A", "IT", 1000.0);
        when(repository.save(any(Employee.class))).thenReturn(saved);

        Employee result = service.createEmployee(dto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Nguyen Van A", result.getFullName());
    }

    @Test
    void deleteEmployee_RemovesCorrectElement() {
        service.deleteEmployee(1L);

        verify(repository).deleteById(1L);
    }
}
