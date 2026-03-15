package com.ai_project.orgmate.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ai_project.orgmate.dao.AttendanceDao;
import com.ai_project.orgmate.dto.Attendance;

@Service
public class AttendanceService {

    private final AttendanceDao attendanceDao;
    private final EmployeeService employeeService;

    public AttendanceService(AttendanceDao attendanceDao, EmployeeService employeeService) {
        this.attendanceDao = attendanceDao;
        this.employeeService = employeeService;
    }

    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        employeeService.getEmployee(employeeId);
        return attendanceDao.findByEmployeeId(employeeId);
    }

    public List<Attendance> getAttendanceByEmployeeAndMonth(Long employeeId, int year, int month) {
        employeeService.getEmployee(employeeId);
        return attendanceDao.findByEmployeeIdAndMonth(employeeId, year, month);
    }
}
