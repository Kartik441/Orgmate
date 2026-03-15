package com.ai_project.orgmate.chat;

import java.util.List;

import com.ai_project.orgmate.dto.Attendance;
import com.ai_project.orgmate.dto.ExpenseClaim;
import com.ai_project.orgmate.dto.LeaveBalance;

public class EmployeeContext {
    private Long employeeId;
    private List<LeaveBalance> leaveBalances;
    private List<ExpenseClaim> pendingClaims;
    private List<Attendance> recentAttendance; // optional

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public List<LeaveBalance> getLeaveBalances() {
        return leaveBalances;
    }

    public void setLeaveBalances(List<LeaveBalance> leaveBalances) {
        this.leaveBalances = leaveBalances;
    }

    public List<ExpenseClaim> getPendingClaims() {
        return pendingClaims;
    }

    public void setPendingClaims(List<ExpenseClaim> pendingClaims) {
        this.pendingClaims = pendingClaims;
    }

    public List<Attendance> getRecentAttendance() {
        return recentAttendance;
    }

    public void setRecentAttendance(List<Attendance> recentAttendance) {
        this.recentAttendance = recentAttendance;
    }
}
