package com.initialProject.ActivityTracker.CustomExceptions;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class IncorretAgeParameterException extends RuntimeException {

    private String message ;
    public IncorretAgeParameterException(String message) {
        super(message);
        this . message = message;

    }


}
