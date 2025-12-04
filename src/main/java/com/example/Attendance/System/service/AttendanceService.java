package com.example.Attendance.System.service;


import com.example.Attendance.System.dto.AttendanceDTO;
import com.example.Attendance.System.dto.AttendanceResponse;
import com.example.Attendance.System.entity.Attendance;
import com.example.Attendance.System.entity.Employee;
import com.example.Attendance.System.repository.AttendanceRepository;
import com.example.Attendance.System.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class AttendanceService {
    @Autowired
    public AttendanceRepository attendanceRepository;
    @Autowired
    public EmployeeRepository employeeRepository;

    public AttendanceResponse addAttendance(AttendanceDTO attendanceDTO) {
        Employee emp=employeeRepository.findById(attendanceDTO.getEmployeeId())
                .orElseThrow(()-> new RuntimeException("Employee not exist"));
        Attendance attendance=new Attendance();
        attendance.setEmployee(emp);
        attendance.setStatus(attendanceDTO.getStatus());
        attendance.setDate(attendanceDTO.getDate());

        Attendance attendance1=attendanceRepository.save(attendance);
        return new AttendanceResponse(
                attendance1.getId(),
                emp.getId(),
                attendance.getDate(),
                attendance.getStatus(),
                "Attendance marked successfully"
        );

    }
}
