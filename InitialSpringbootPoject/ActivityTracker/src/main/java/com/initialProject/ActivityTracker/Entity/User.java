package com.initialProject.ActivityTracker.Entity;

import com.initialProject.ActivityTracker.CustomAnnottaions.AgeConstraint;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "UserInfo")
public class User {

    @Id
    @SequenceGenerator(sequenceName = "UserIdSeqGenerator" , name = "UserIdSeqGenerator")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "UserIdSeqGenerator")
    @Column(name = "User_ID")
    private long ID;

    @NotNull
    private String First_Name;

    private String Last_Name;


    private String age;

}
