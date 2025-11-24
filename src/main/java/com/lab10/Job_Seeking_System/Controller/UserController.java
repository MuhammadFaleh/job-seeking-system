package com.lab10.Job_Seeking_System.Controller;

import com.lab10.Job_Seeking_System.Api.ApiResponse;
import com.lab10.Job_Seeking_System.Model.User;
import com.lab10.Job_Seeking_System.Service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;

    @GetMapping("/get-users")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/create-user")
    public ResponseEntity<?> createUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if(userService.createUser(user)){
            return ResponseEntity.status(200).body(new ApiResponse("user created successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("user already exist"));
    }

    @PutMapping("/update-user/{userID}")
    public ResponseEntity<?> updateUser(@PathVariable Integer userID,@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if(userService.updateUser(userID,user)){
            return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("user doesn't exist"));
    }

    @DeleteMapping("/delete-user/{userID}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer userID){
        if(userService.deleteUser(userID)){
            return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("user doesn't exist"));
    }
}
