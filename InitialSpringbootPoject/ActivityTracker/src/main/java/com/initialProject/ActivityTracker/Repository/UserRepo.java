package com.initialProject.ActivityTracker.Repository;

import com.initialProject.ActivityTracker.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {


}
