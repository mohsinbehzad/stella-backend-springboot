package com.example.employeecrud.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

/**
 * The ACTUAL LOGIC behind @ValidDepartment. Spring calls isValid()
 * automatically whenever a field annotated with @ValidDepartment is
 * checked (as part of @Valid on a controller parameter).
 *
 * ConstraintValidator<ValidDepartment, String> means:
 *   - ValidDepartment -> the annotation this validator backs
 *   - String          -> the type of field it validates (department is a String)
 */
public class DepartmentValidator implements ConstraintValidator<ValidDepartment, String> {

    private static final Set<String> ALLOWED_DEPARTMENTS = Set.of(
            "Engineering", "Sales", "HR", "Finance", "Marketing"
    );

    @Override
    public boolean isValid(String department, ConstraintValidatorContext context) {
        if (department == null) {
            return false; // let @NotBlank handle the "missing" case with its own message
        }
        return ALLOWED_DEPARTMENTS.contains(department);
    }
}
