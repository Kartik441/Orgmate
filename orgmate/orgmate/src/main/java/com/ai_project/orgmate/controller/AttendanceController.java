package com.ai_project.orgmate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.ai_project.orgmate.dto.Attendance;
import com.ai_project.orgmate.service.AttendanceService;

@RestController
@RequestMapping("/employees/{employeeId}/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping
    public List<Attendance> getAttendance(
            @PathVariable Long employeeId,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer month) {

        if (year != null && month != null) {
            return attendanceService.getAttendanceByEmployeeAndMonth(employeeId, year, month);
        }
        return attendanceService.getAttendanceByEmployee(employeeId);
    }
}
