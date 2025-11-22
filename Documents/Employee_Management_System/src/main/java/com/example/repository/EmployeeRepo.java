package com.example.repository;

import com.example.model.Employee;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE employee AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAutoIncrement();
}
