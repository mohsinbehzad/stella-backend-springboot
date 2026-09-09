package com.example.employeecrud.dto;

import com.example.employeecrud.validation.ValidDepartment;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * REQUEST DTO (Data Transfer Object).
 *
 * This is what the CLIENT sends us in a POST/PUT body - NOT the same
 * class as our MongoDB document (Employee). Keeping them separate
 * means:
 *   - The client never sees or controls internal fields like "id"
 *   - We can validate incoming data strictly, independent of how we
 *     store it
 *   - We can change our database schema later without breaking the
 *     API contract, and vice versa
 *
 * VALIDATION ANNOTATIONS (checked automatically when the controller
 * uses @Valid on this type):
 *   @NotBlank  -> string must exist AND not be empty/whitespace-only
 *   @NotNull   -> value must be present (works on any type, e.g. Double)
 *   @Email     -> must be a syntactically valid email address
 *   @Size      -> string length must fall within min/max
 *   @Min / @Max -> numeric value must fall within a range
 *   @Pattern   -> string must match a given regex
 *   @ValidDepartment -> OUR OWN custom annotation (see validation package)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    private String email;

    @NotNull(message = "Salary is required")
    @Min(value = 20000, message = "Salary must be at least 20000")
    @Max(value = 10000000, message = "Salary must not exceed 10,000,000")
    private Double salary;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\d{4}-\\d{7}$", message = "Phone must match format 0300-1234567")
    private String phone;

    @NotBlank(message = "Department is required")
    @ValidDepartment
    private String department;
}
