package com.ai_project.orgmate.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.ai_project.orgmate.dao.ExpenseClaimDao;
import com.ai_project.orgmate.dto.ExpenseClaim;

@Service
public class ExpenseClaimService {

    private final ExpenseClaimDao expenseClaimDao;
    private final EmployeeService employeeService;

    public ExpenseClaimService(ExpenseClaimDao expenseClaimDao, EmployeeService employeeService) {
        this.expenseClaimDao = expenseClaimDao;
        this.employeeService = employeeService;
    }

    public List<ExpenseClaim> getExpenseClaims(Long employeeId) {
        employeeService.getEmployee(employeeId);
        return expenseClaimDao.findByEmployeeId(employeeId);
    }

    public List<ExpenseClaim> getExpenseClaimsByStatus(Long employeeId, String status) {
        employeeService.getEmployee(employeeId);
        return expenseClaimDao.findByEmployeeIdAndStatus(employeeId, status);
    }
}
