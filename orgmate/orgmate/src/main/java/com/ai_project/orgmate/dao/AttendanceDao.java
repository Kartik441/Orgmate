package com.ai_project.orgmate.dao;

import java.util.List;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ai_project.orgmate.dto.Attendance;
import com.ai_project.orgmate.rowMapper.AttendanceRowMapper;

@Repository
public class AttendanceDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public AttendanceDao(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Attendance> findByEmployeeId(Long employeeId) {
        String sql = """
                SELECT id, employee_id, attendance_date, check_in_time, check_out_time
                FROM attendance
                WHERE employee_id = :employeeId
                ORDER BY attendance_date DESC
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", employeeId);

        return jdbcTemplate.query(sql, params, new AttendanceRowMapper());
    }

    public List<Attendance> findByEmployeeIdAndMonth(Long employeeId, int year, int month) {
        String sql = """
                SELECT id, employee_id, attendance_date, check_in_time, check_out_time
                FROM attendance
                WHERE employee_id = :employeeId
                  AND YEAR(attendance_date) = :year
                  AND MONTH(attendance_date) = :month
                ORDER BY attendance_date DESC
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("employeeId", employeeId)
                .addValue("year", year)
                .addValue("month", month);

        return jdbcTemplate.query(sql, params, new AttendanceRowMapper());
    }
}
