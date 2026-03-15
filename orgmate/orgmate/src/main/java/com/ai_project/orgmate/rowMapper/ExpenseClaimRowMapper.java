package com.ai_project.orgmate.rowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ai_project.orgmate.dto.ExpenseClaim;

public class ExpenseClaimRowMapper implements RowMapper<ExpenseClaim> {
    @Override
    public ExpenseClaim mapRow(ResultSet rs, int rowNum) throws SQLException {
        ExpenseClaim e = new ExpenseClaim();
        e.setId(rs.getLong("id"));
        e.setEmployeeId(rs.getLong("employee_id"));
        e.setClaimType(rs.getString("claim_type"));
        e.setAmount(rs.getBigDecimal("amount"));
        e.setClaimDate(rs.getDate("claim_date").toLocalDate());
        e.setStatus(rs.getString("status"));
        e.setRemark(rs.getString("remark"));
        return e;
    }
}
