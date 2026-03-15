package com.ai_project.orgmate.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LeaveBalance {
    private Long id;
    private Long employeeId;
    private String leaveType;
    private int remainingDays;

}
