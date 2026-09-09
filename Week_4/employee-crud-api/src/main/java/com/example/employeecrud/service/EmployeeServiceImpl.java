package com.example.employeecrud.service;

import com.example.employeecrud.dto.EmployeeRequest;
import com.example.employeecrud.dto.EmployeeResponse;
import com.example.employeecrud.exception.DuplicateEmailException;
import com.example.employeecrud.exception.EmployeeNotFoundException;
import com.example.employeecrud.mapper.EmployeeMapper;
import com.example.employeecrud.model.Employee;
import com.example.employeecrud.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Slf4j (Lombok) gives us a ready-to-use "log" field - this is the
 * LOGGING topic from Week 4. Instead of System.out.println (which
 * can't be filtered, timestamped, or turned off in production), we
 * use log.info/log.warn/log.error, which respects the levels
 * configured in application.yml.
 *
 * @RequiredArgsConstructor (Lombok) generates a constructor for every
 * `final` field below - this REPLACES the @Autowired constructor we
 * hand-wrote in earlier weeks' services. Same dependency injection
 * result, less boilerplate.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        log.info("Fetching all employees");
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(String id) {
        log.info("Fetching employee with id={}", id);
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
        return employeeMapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        log.info("Creating employee with email={}", request.getEmail());

        // Business rule: no two employees should share an email.
        // This is validation the annotations CAN'T do, since it
        // requires checking against the database, not just the
        // shape of the incoming data.
        employeeRepository.findByEmail(request.getEmail()).ifPresent(existing -> {
            throw new DuplicateEmailException(request.getEmail());
        });

        Employee employee = employeeMapper.toEntity(request);
        Employee saved = employeeRepository.save(employee);
        log.info("Created employee with id={}", saved.getId());
        return employeeMapper.toResponse(saved);
    }

    @Override
    public EmployeeResponse updateEmployee(String id, EmployeeRequest request) {
        log.info("Updating employee with id={}", id);
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        Employee employee = employeeMapper.toEntity(request);
        employee.setId(id);
        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toResponse(saved);
    }

    @Override
    public void deleteEmployee(String id) {
        log.info("Deleting employee with id={}", id);
        if (!employeeRepository.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeResponse> getEmployeesByDepartment(String department) {
        log.info("Fetching employees in department={}", department);
        return employeeRepository.findByDepartment(department).stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public List<EmployeeResponse> getEmployeesEarningAbove(Double salary) {
        log.info("Fetching employees earning above {}", salary);
        return employeeRepository.findBySalaryGreaterThan(salary).stream()
                .map(employeeMapper::toResponse)
                .toList();
    }
}
