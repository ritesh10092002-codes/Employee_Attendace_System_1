package com.example.Attendance.System.dto;

import com.example.Attendance.System.entity.Attendance;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeAttendanceResponse {
    private Long employeeId;
    private String name;
    private List<Attendace1Response> attendances;
}
