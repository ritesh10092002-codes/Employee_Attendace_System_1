package com.example.Attendance.System.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class Attendace1Response{
private LocalDate date;
private String status;
}
