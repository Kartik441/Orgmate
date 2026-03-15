package com.ai_project.orgmate.dao;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ai_project.orgmate.dto.Employee;
import com.ai_project.orgmate.dto.LeaveBalance;
import com.ai_project.orgmate.rowMapper.EmployeeRowMapper;
import com.ai_project.orgmate.rowMapper.LeaveBalanceRowMapper;

@Repository
public class EmployeeDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public EmployeeDao(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Employee> findById(Long id) {
        String sql = "SELECT id, name, email, role, grade, join_date FROM employee WHERE id = :id";
        Map<String, Object> params = Map.of("id", id);
        List<Employee> list = jdbcTemplate.query(sql, params, new EmployeeRowMapper());
        return list.stream().findFirst();
    }

    public List<LeaveBalance> findLeaveBalancesByEmployeeId(Long employeeId) {
        String sql = "SELECT id, employee_id, leave_type, remaining_days " +
                "FROM leave_balance WHERE employee_id = :employeeId";
        Map<String, Object> params = Map.of("employeeId", employeeId);
        return jdbcTemplate.query(sql, params, new LeaveBalanceRowMapper());
    }
}
