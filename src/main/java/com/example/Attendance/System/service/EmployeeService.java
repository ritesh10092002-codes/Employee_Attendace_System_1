package com.example.Attendance.System.service;


import com.example.Attendance.System.dto.Attendace1Response;
import com.example.Attendance.System.dto.EmployeeAttendanceResponse;
import com.example.Attendance.System.dto.EmployeeDTO;
import com.example.Attendance.System.dto.MonthlyAttendanceResponse;
import com.example.Attendance.System.entity.Attendance;
import com.example.Attendance.System.entity.Employee;
import com.example.Attendance.System.repository.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    public EmployeeRepository employeeRepository;
    @Autowired
    public ModelMapper modelMapper;


    public EmployeeDTO addNewEmployee(EmployeeDTO employeeDTO) {
        if (employeeDTO.getEmail() != null &&
                employeeRepository.existsByEmail(employeeDTO.getEmail())) {
            throw new RuntimeException("Employee already exists with email: " + employeeDTO.getEmail());

        }
        else {
            Employee saveEmployee = modelMapper.map(employeeDTO, Employee.class);
            Employee savedEmployee = employeeRepository.save(saveEmployee);
            return modelMapper.map(savedEmployee, EmployeeDTO.class);
        }

    }

    public EmployeeAttendanceResponse getAttendanceEmployee(Long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<Attendace1Response> attendanceList = emp.getAttendaceList()
                .stream()
                .map(a -> new Attendace1Response(a.getDate(), a.getStatus()))
                .toList();

        return new EmployeeAttendanceResponse(
                emp.getId(),
                emp.getName(),
                attendanceList
        );


    }

    public MonthlyAttendanceResponse getMonthlyReport(Long id, int month, int year) {
        Employee emp=employeeRepository.findById(id).orElseThrow();

        List<Attendance> monthlyData = emp.getAttendaceList()
                .stream()
                .filter(a -> a.getDate().getMonthValue() == month &&
                        a.getDate().getYear() == year)
                .toList();

        int presentDays = (int) monthlyData.stream()
                .filter(a -> a.getStatus().equalsIgnoreCase("P"))
                .count();

        int absentDays= (int) monthlyData.stream()
                .filter(a -> a.getStatus().equalsIgnoreCase("A"))
                .count();
        int totalWorkingDays = presentDays + absentDays;
        String monthName = Month.of(month).name();      // DECEMBER
        monthName = monthName.substring(0,1) + monthName.substring(1).toLowerCase();

        return new MonthlyAttendanceResponse(
                emp.getId(),
                emp.getName(),
                monthName,
                presentDays,
                absentDays,
                totalWorkingDays
        );
    }
}

