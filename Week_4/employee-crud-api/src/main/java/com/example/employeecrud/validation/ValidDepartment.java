package com.example.employeecrud.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * CUSTOM VALIDATION ANNOTATION.
 *
 * @NotNull, @NotBlank, @Email etc. are BUILT INTO Jakarta Bean
 * Validation - Spring didn't write them, the spec did, and Hibernate
 * Validator implements them.
 *
 * @ValidDepartment is different: WE define it ourselves. It works
 * exactly like a built-in annotation from the outside (you just put
 * it above a field), but the actual checking logic lives in
 * DepartmentValidator.java, which we also wrote ourselves.
 *
 * This lets us validate business rules that don't fit any built-in
 * annotation - here, "the department must be one of our company's
 * real departments."
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DepartmentValidator.class)
public @interface ValidDepartment {

    // Default error message shown when validation fails
    String message() default "Department must be one of: Engineering, Sales, HR, Finance, Marketing";

    // Required boilerplate for any custom Bean Validation annotation
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
