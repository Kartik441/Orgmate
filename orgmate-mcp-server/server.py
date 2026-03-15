from mcp.server.fastmcp import FastMCP
import httpx

mcp = FastMCP("OrgMate MCP Server")

JAVA_BASE_URL = "http://localhost:8080"


@mcp.tool()
def get_leave_balance(employee_id: int) -> dict:
    """
    Get leave balance for a given employee.
    Proxies to: GET /employees/{employeeId}/leave-balance
    """
    url = f"{JAVA_BASE_URL}/employees/{employee_id}/leave-balance"
    try:
        resp = httpx.get(url, timeout=5.0)
        resp.raise_for_status()
        data = resp.json()
        return {"employeeId": employee_id, "leaveBalance": data}
    except httpx.HTTPError as e:
        return {"error": f"Failed to fetch leave balance: {str(e)}", "employeeId": employee_id}


@mcp.tool()
def get_pending_expense_claims(employee_id: int) -> dict:
    """
    Get pending expense claims for a given employee.
    Proxies to: GET /employees/{employeeId}/expense-claims?status=PENDING
    """
    url = f"{JAVA_BASE_URL}/employees/{employee_id}/expense-claims"
    params = {"status": "PENDING"}
    try:
        resp = httpx.get(url, params=params, timeout=5.0)
        resp.raise_for_status()
        data = resp.json()
        return {"employeeId": employee_id, "pendingClaims": data}
    except httpx.HTTPError as e:
        return {"error": f"Failed to fetch pending expense claims: {str(e)}", "employeeId": employee_id}


@mcp.tool()
def get_recent_attendance(employee_id: int, year: int, month: int) -> dict:
    """
    Get recent attendance for a given employee and month.
    Proxies to: GET /employees/{employeeId}/attendance?year=YYYY&month=MM
    """
    url = f"{JAVA_BASE_URL}/employees/{employee_id}/attendance"
    params = {"year": year, "month": month}
    try:
        resp = httpx.get(url, params=params, timeout=5.0)
        resp.raise_for_status()
        data = resp.json()
        return {
            "employeeId": employee_id,
            "year": year,
            "month": month,
            "attendance": data,
        }
    except httpx.HTTPError as e:
        return {
            "error": f"Failed to fetch attendance: {str(e)}",
            "employeeId": employee_id,
            "year": year,
            "month": month,
        }


if __name__ == "__main__":
    mcp.run()
