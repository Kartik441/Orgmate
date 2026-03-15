package com.ai_project.orgmate.rowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ai_project.orgmate.dto.Employee;

public class EmployeeRowMapper implements RowMapper<Employee> {
    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee e = new Employee();
        e.setId(rs.getLong("id"));
        e.setName(rs.getString("name"));
        e.setEmail(rs.getString("email"));
        e.setRole(rs.getString("role"));
        e.setGrade(rs.getString("grade"));
        e.setJoinDate(rs.getDate("join_date").toLocalDate());
        return e;
    }
}
