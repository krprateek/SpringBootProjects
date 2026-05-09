package com.initialProject.ActivityTracker.CustomAnnottaions;

import com.initialProject.ActivityTracker.Configurations.AgeValidation;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(value = RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AgeValidation.class)
@Target({ElementType.FIELD})
public @interface AgeConstraint {
    String message() default "Invalid Age";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
