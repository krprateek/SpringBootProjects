package com.initialProject.ActivityTracker.Contoller;

import com.initialProject.ActivityTracker.Dto.UserDto;
import com.initialProject.ActivityTracker.Entity.User;
import com.initialProject.ActivityTracker.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/User")
public class UserController {

    UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping(value = "/addUser" , method = RequestMethod.POST)
    public ResponseEntity<String> addUser(@Valid @RequestBody UserDto user) {

          userService.addUser(user);
          return ResponseEntity.ok().body("User Added");

    }
}
