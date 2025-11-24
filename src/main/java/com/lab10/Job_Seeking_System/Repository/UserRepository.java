package com.lab10.Job_Seeking_System.Repository;

import com.lab10.Job_Seeking_System.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
