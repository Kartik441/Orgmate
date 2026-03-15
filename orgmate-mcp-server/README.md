# OrgMate MCP Server (Python)

This is a small Model Context Protocol (MCP) server that exposes the OrgMate Java backend as tools for AI agents.

## Tools

1. `get_leave_balance(employee_id: int) -> dict`
    - Description: Returns the leave balance for an employee.
    - Java endpoint: `GET /employees/{employeeId}/leave-balance`

2. `get_pending_expense_claims(employee_id: int) -> dict`
    - Description: Returns pending expense claims for an employee.
    - Java endpoint: `GET /employees/{employeeId}/expense-claims?status=PENDING`

3. `get_recent_attendance(employee_id: int, year: int, month: int) -> dict`
    - Description: Returns attendance records for an employee in a given month.
    - Java endpoint: `GET /employees/{employeeId}/attendance?year=YYYY&month=MM`

## How it works

- The MCP server is implemented in Python using the official `mcp` SDK.
- Each MCP tool is a thin wrapper around a Java Spring Boot REST API, called via HTTP (`httpx`).
- AI hosts that support MCP (e.g., Claude Desktop) can call these tools to fetch live employee data while a separate RAG pipeline in Java answers policy questions.
