package com.example.demo;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee sampleEmployee;

    @BeforeEach
    void setUp() {
        sampleEmployee = Employee.builder()
                .id(1L)
                .firstName("Arjun")
                .lastName("Kumar")
                .email("arjun@example.com")
                .department("Engineering")
                .salary(90000.0)
                .build();
    }

    @Test
    void shouldReturnAllEmployees() {
        when(employeeRepository.findAll()).thenReturn(List.of(sampleEmployee));
        List<Employee> result = employeeService.getAllEmployees();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("Arjun");
    }

    @Test
    void shouldReturnEmployeeById() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        Employee result = employeeService.getEmployeeById(1L);
        assertThat(result.getEmail()).isEqualTo("arjun@example.com");
    }

    @Test
    void shouldThrowWhenEmployeeNotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> employeeService.getEmployeeById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("not found");
    }

    @Test
    void shouldCreateEmployee() {
        when(employeeRepository.existsByEmail(sampleEmployee.getEmail())).thenReturn(false);
        when(employeeRepository.save(sampleEmployee)).thenReturn(sampleEmployee);
        Employee result = employeeService.createEmployee(sampleEmployee);
        assertThat(result.getId()).isEqualTo(1L);
        verify(employeeRepository, times(1)).save(sampleEmployee);
    }

    @Test
    void shouldThrowWhenDuplicateEmail() {
        when(employeeRepository.existsByEmail(sampleEmployee.getEmail())).thenReturn(true);
        assertThatThrownBy(() -> employeeService.createEmployee(sampleEmployee))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Email already exists");
    }

    @Test
    void shouldDeleteEmployee() {
        when(employeeRepository.existsById(1L)).thenReturn(true);
        employeeService.deleteEmployee(1L);
        verify(employeeRepository).deleteById(1L);
    }
}
