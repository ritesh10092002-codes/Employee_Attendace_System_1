package com.example.Attendance.System.dto;

import lombok.*;
import org.springframework.stereotype.Component;

//DTO should not be @component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;
    private String name;
    private String department;
    private String email;

}
