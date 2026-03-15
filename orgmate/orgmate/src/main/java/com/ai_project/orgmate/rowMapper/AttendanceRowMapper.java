package com.ai_project.orgmate.rowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.ai_project.orgmate.dto.Attendance;

public class AttendanceRowMapper implements RowMapper<Attendance> {
    @Override
    public Attendance mapRow(ResultSet rs, int rowNum) throws SQLException {
        Attendance a = new Attendance();
        a.setId(rs.getLong("id"));
        a.setEmployeeId(rs.getLong("employee_id"));
        a.setAttendanceDate(rs.getDate("attendance_date").toLocalDate());

        if (rs.getTime("check_in_time") != null) {
            a.setCheckInTime(rs.getTime("check_in_time").toLocalTime());
        }
        if (rs.getTime("check_out_time") != null) {
            a.setCheckOutTime(rs.getTime("check_out_time").toLocalTime());
        }
        return a;
    }
}
