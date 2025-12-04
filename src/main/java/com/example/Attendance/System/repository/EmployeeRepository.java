package com.example.Attendance.System.repository;

import com.example.Attendance.System.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee,Long> {
    boolean existsByEmail(String email);

//    boolean existsById(Long id);
}
