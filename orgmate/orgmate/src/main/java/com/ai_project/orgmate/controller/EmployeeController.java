package com.ai_project.orgmate.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai_project.orgmate.dto.Employee;
import com.ai_project.orgmate.dto.LeaveBalance;
import com.ai_project.orgmate.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return employeeService.getEmployee(id);
    }

    @GetMapping("/{id}/leave-balance")
    public List<LeaveBalance> getLeaveBalance(@PathVariable Long id) {
        return employeeService.getLeaveBalances(id);
    }
}
