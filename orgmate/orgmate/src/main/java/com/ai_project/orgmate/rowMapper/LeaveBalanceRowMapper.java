package com.ai_project.orgmate.rowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ai_project.orgmate.dto.LeaveBalance;

public class LeaveBalanceRowMapper implements RowMapper<LeaveBalance> {
    @Override
    public LeaveBalance mapRow(ResultSet rs, int rowNum) throws SQLException {
        LeaveBalance lb = new LeaveBalance();
        lb.setId(rs.getLong("id"));
        lb.setEmployeeId(rs.getLong("employee_id"));
        lb.setLeaveType(rs.getString("leave_type"));
        lb.setRemainingDays(rs.getInt("remaining_days"));
        return lb;
    }
}
