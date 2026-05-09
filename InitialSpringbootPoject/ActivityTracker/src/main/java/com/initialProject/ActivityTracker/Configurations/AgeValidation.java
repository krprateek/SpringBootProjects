package com.initialProject.ActivityTracker.Configurations;

import com.initialProject.ActivityTracker.CustomAnnottaions.AgeConstraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.Annotation;
import java.time.LocalDate;
import java.time.Period;

public class AgeValidation implements ConstraintValidator<AgeConstraint, String> {

    @Override
    public boolean isValid(String UserAge, ConstraintValidatorContext constraintValidatorContext) {

        int age = Integer.parseInt(UserAge);


        if(age < 0) {
            constraintValidatorContext.disableDefaultConstraintViolation();
            constraintValidatorContext.buildConstraintViolationWithTemplate("Age cannot be less then zero").addConstraintViolation();
            return false;
        }

        if (age>100)
        {
            constraintValidatorContext.disableDefaultConstraintViolation();
            constraintValidatorContext.buildConstraintViolationWithTemplate("Age cannot be more then 100").addConstraintViolation();
            return false;
        }

        return true;
    }
}
