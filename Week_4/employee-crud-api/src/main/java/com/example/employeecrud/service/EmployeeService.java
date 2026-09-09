package com.example.employeecrud.service;

import com.example.employeecrud.dto.EmployeeRequest;
import com.example.employeecrud.dto.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    List<EmployeeResponse> getAllEmployees();
    EmployeeResponse getEmployeeById(String id);
    EmployeeResponse createEmployee(EmployeeRequest request);
    EmployeeResponse updateEmployee(String id, EmployeeRequest request);
    void deleteEmployee(String id);
    List<EmployeeResponse> getEmployeesByDepartment(String department);
    List<EmployeeResponse> getEmployeesEarningAbove(Double salary);
}
