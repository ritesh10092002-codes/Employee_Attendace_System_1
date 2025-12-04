package com.example.Attendance.System.controller;

import com.example.Attendance.System.dto.*;
import com.example.Attendance.System.entity.Employee;
import com.example.Attendance.System.service.AttendanceService;
import com.example.Attendance.System.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class Controller {

    @Autowired
    public EmployeeService employeeService;
    @Autowired
    public AttendanceService attendanceService;

  @PostMapping("/add")
    public ResponseEntity<EmployeeDTO> addNewEmployee(@RequestBody EmployeeDTO employeeDTO){
      EmployeeDTO ispresent=employeeService.addNewEmployee(employeeDTO);
      if(ispresent!=null){
          return ResponseEntity.ok(ispresent);
      }
      return ResponseEntity.ok(null);
  }

  @PostMapping("/attendance")
    public ResponseEntity<AttendanceResponse> addAttenanceById(@RequestBody AttendanceDTO attendanceDTO){
      AttendanceResponse addAttendance=attendanceService.addAttendance(attendanceDTO);
      if(addAttendance!=null){
          return ResponseEntity.ok(addAttendance);
      }
      else{
          return ResponseEntity.ok(null);
      }
  }
  @GetMapping("/attendance/employee/{id}")
    public EmployeeAttendanceResponse getAttendanceByEmployeeId(@PathVariable Long id){
      EmployeeAttendanceResponse emp=employeeService.getAttendanceEmployee(id);
      return emp;
  }

    @GetMapping("/employee/{id}/report")
    public MonthlyAttendanceResponse getMonthlyReport(
            @PathVariable Long id,
            @RequestParam int month,
            @RequestParam int year
    ) {
        return employeeService.getMonthlyReport(id, month, year);
    }

}
