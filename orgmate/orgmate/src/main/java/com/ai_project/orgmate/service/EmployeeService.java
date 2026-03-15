package com.ai_project.orgmate.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ai_project.orgmate.dao.EmployeeDao;
import com.ai_project.orgmate.dto.Employee;
import com.ai_project.orgmate.dto.LeaveBalance;

@Service
public class EmployeeService {

    private final EmployeeDao employeeDao;

    public EmployeeService(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public Employee getEmployee(Long id) {
        return employeeDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }

    public List<LeaveBalance> getLeaveBalances(Long employeeId) {
        getEmployee(employeeId);
        return employeeDao.findLeaveBalancesByEmployeeId(employeeId);
    }
}
