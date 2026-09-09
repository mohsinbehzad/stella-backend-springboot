package com.example.employeecrud.controller;

import com.example.employeecrud.dto.EmployeeRequest;
import com.example.employeecrud.dto.EmployeeResponse;
import com.example.employeecrud.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Valid on the @RequestBody parameter is what actually TRIGGERS the
 * flow from your notes:
 *
 *   Client -> Request -> @Valid -> Validation -> Valid? -> Yes: Service
 *                                                        -> No: Exception
 *
 * If any constraint in EmployeeRequest fails (@NotBlank, @Email,
 * @ValidDepartment, etc.), Spring throws MethodArgumentNotValidException
 * BEFORE createEmployee()'s body even runs - GlobalExceptionHandler
 * catches it and returns 400 with field-level details.
 *
 * Every method returns ResponseEntity<T> so we control the exact
 * HTTP status code returned, not just the body.
 */
@Slf4j
@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable String id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        log.info("Received request to create employee: {}", request.getEmail());
        EmployeeResponse created = employeeService.createEmployee(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable String id, @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<List<EmployeeResponse>> getEmployeesByDepartment(@PathVariable String department) {
        return ResponseEntity.ok(employeeService.getEmployeesByDepartment(department));
    }

    @GetMapping("/earning-above/{salary}")
    public ResponseEntity<List<EmployeeResponse>> getEmployeesEarningAbove(@PathVariable Double salary) {
        return ResponseEntity.ok(employeeService.getEmployeesEarningAbove(salary));
    }
}
