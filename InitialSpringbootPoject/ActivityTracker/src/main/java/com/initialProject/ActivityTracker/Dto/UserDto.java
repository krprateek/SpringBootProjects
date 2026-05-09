package com.initialProject.ActivityTracker.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.initialProject.ActivityTracker.CustomAnnottaions.AgeConstraint;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    @JsonProperty(value = "First_name")
    @NotNull
    private String firstName;

    @JsonProperty(value = "Last_name")
    private String lastName;

    @AgeConstraint
    @JsonProperty(value = "User_Age")
    private String age;
}
