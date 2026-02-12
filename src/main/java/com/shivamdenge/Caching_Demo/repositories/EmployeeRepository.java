package com.shivamdenge.Caching_Demo.repositories;

import com.shivamdenge.Caching_Demo.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByEmail(String email);
}
