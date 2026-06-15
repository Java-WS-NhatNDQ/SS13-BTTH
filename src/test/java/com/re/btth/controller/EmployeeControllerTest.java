package com.re.btth.controller;

import com.re.btth.dto.EmployeeDto;
import com.re.btth.entity.Employee;
import com.re.btth.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private EmployeeService service;

    @Test
    void getAllEmployees_ShouldReturn200AndList() throws Exception {
        when(service.getAllEmployees()).thenReturn(List.of(
                new Employee(1L, "Nguyen Van A", "IT", 1000.0)
        ));

        mockMvc.perform(get("/api/employees")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void getById_Found_ShouldReturn200() throws Exception {
        when(service.getEmployeeById(1L)).thenReturn(
                new Employee(1L, "Nguyen Van A", "IT", 1000.0)
        );

        mockMvc.perform(get("/api/employees/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getById_NotFound_ShouldReturn404() throws Exception {
        when(service.getEmployeeById(1L)).thenReturn(null);

        mockMvc.perform(get("/api/employees/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void createEmployee_ShouldReturn201() throws Exception {
        EmployeeDto dto = new EmployeeDto("Nguyen Van A", "IT", 1000.0);
        when(service.createEmployee(any(EmployeeDto.class))).thenReturn(
                new Employee(1L, "Nguyen Van A", "IT", 1000.0)
        );

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}
