package com.example.Attendance.System.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class MonthlyAttendanceResponse {
    private Long employeeId;
    private String name;
    private String month;
    private int presentDays;
    private int absentDays;
    private int totalWorkingDays;
}
