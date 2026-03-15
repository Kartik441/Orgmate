package com.ai_project.orgmate.dao;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ai_project.orgmate.dto.ExpenseClaim;
import com.ai_project.orgmate.rowMapper.ExpenseClaimRowMapper;

@Repository
public class ExpenseClaimDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public ExpenseClaimDao(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ExpenseClaim> findByEmployeeId(Long employeeId) {
        String sql = """
                SELECT id, employee_id, claim_type, amount, claim_date, status, remark
                FROM expense_claim
                WHERE employee_id = :employeeId
                ORDER BY claim_date DESC
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", employeeId);

        return jdbcTemplate.query(sql, params, new ExpenseClaimRowMapper());
    }

    public List<ExpenseClaim> findByEmployeeIdAndStatus(Long employeeId, String status) {
        String sql = """
                SELECT id, employee_id, claim_type, amount, claim_date, status, remark
                FROM expense_claim
                WHERE employee_id = :employeeId
                  AND status = :status
                ORDER BY claim_date DESC
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", employeeId)
                .addValue("status", status);

        return jdbcTemplate.query(sql, params, new ExpenseClaimRowMapper());
    }
}
