package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Derived query method
    Optional<Employee> findByEmail(String email);

    // Find by department
    List<Employee> findByDepartment(String department);

    // Custom JPQL query
    @Query("SELECT e FROM Employee e WHERE e.salary >= :minSalary")
    List<Employee> findBySalaryGreaterThanEqual(@Param("minSalary") Double minSalary);

    // Native SQL query
    @Query(value = "SELECT * FROM employees WHERE LOWER(first_name) LIKE LOWER(CONCAT('%', :name, '%'))",
           nativeQuery = true)
    List<Employee> searchByFirstName(@Param("name") String name);

    boolean existsByEmail(String email);
}
