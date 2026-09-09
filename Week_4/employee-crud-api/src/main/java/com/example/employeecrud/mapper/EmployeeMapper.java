package com.example.employeecrud.mapper;

import com.example.employeecrud.dto.EmployeeRequest;
import com.example.employeecrud.dto.EmployeeResponse;
import com.example.employeecrud.model.Employee;
import org.springframework.stereotype.Component;

/**
 * MAPPER LAYER: converts between our three "shapes" of employee data:
 *
 *   EmployeeRequest (from client) --toEntity()--> Employee (in MongoDB)
 *   Employee (from MongoDB)       --toResponse()--> EmployeeResponse (to client)
 *
 * Why not just reuse one class everywhere? Because Request, Entity,
 * and Response often need to diverge (different validation, hidden
 * fields, extra computed fields) even when they look identical today.
 * Centralizing the conversion logic here means the Service layer
 * never manually copies fields itself - it just calls the mapper.
 *
 * (This is a hand-written mapper. Larger projects sometimes use a
 * library like MapStruct to auto-generate this class instead - worth
 * knowing that exists, but a plain @Component like this is perfectly
 * fine and easier to understand for learning purposes.)
 */
@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest request) {
        return Employee.builder()
                .name(request.getName())
                .email(request.getEmail())
                .salary(request.getSalary())
                .phone(request.getPhone())
                .department(request.getDepartment())
                .build();
    }

    public EmployeeResponse toResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .phone(employee.getPhone())
                .department(employee.getDepartment())
                .build();
    }
}
