package com.example.employeecrud.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * RESPONSE DTO - what we send BACK to the client.
 *
 * Separate from EmployeeRequest (incoming, has validation rules) and
 * from Employee (the MongoDB document). This separation means we
 * control exactly what shape of data leaves our API, regardless of
 * how the request looked or how it's stored internally.
 *
 * Here it happens to have the same fields as Employee, but in a real
 * app this is where you'd DROP sensitive fields (like a password
 * hash) or ADD computed fields (like a formatted display name) before
 * sending data back out.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponse {
    private String id;
    private String name;
    private String email;
    private Double salary;
    private String phone;
    private String department;
}
