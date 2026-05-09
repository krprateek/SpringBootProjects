package com.initialProject.ActivityTracker.Service;

import com.initialProject.ActivityTracker.Dto.UserDto;
import com.initialProject.ActivityTracker.Entity.User;
import com.initialProject.ActivityTracker.Repository.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    UserRepo userRepo;
    public UserService(UserRepo repo) {
        this.userRepo = repo;
    }

    public void addUser(UserDto user) {

         userRepo.save( User.builder().First_Name(user.getFirstName()).
                Last_Name(user.getLastName()).age(user.getAge()).build());

    }
}
