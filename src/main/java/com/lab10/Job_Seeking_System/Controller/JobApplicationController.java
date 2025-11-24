package com.lab10.Job_Seeking_System.Controller;

import com.lab10.Job_Seeking_System.Api.ApiResponse;
import com.lab10.Job_Seeking_System.Model.JobApplication;
import com.lab10.Job_Seeking_System.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/application")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;


    @GetMapping("/get-applications")
    public ResponseEntity<?> getApplications(){
        return ResponseEntity.status(200).body(jobApplicationService.getJobApplications());
    }

    @PostMapping("/create-application")
    public ResponseEntity<?> createJob(@RequestBody @Valid JobApplication jobApplication, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        int status = jobApplicationService.createJobApplications(jobApplication);
        switch (status){
            case 1 -> {return ResponseEntity.status(200).body(new ApiResponse("job application created successfully"));}
            case 0 -> {return ResponseEntity.status(400).body(new ApiResponse("job application exist"));}
            case -1 -> {return ResponseEntity.status(400).body(new ApiResponse("no user found"));}
            case -2 -> {return ResponseEntity.status(400).body(new ApiResponse("no job found"));}
            default -> {return ResponseEntity.status(400).body(new ApiResponse("user not a job seeker"));}
        }
    }

    @PutMapping("/update-application/{applicationID}")
    public ResponseEntity<?> updateJob(@PathVariable Integer applicationID, @RequestBody @Valid JobApplication jobApplication, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        int status = jobApplicationService.updateJobApplication(applicationID,jobApplication);
        switch (status){
            case 1 -> {return ResponseEntity.status(200).body(new ApiResponse("job application updated successfully"));}
            case -1 -> {return ResponseEntity.status(400).body(new ApiResponse("no user found"));}
            case -2 -> {return ResponseEntity.status(400).body(new ApiResponse("no job found"));}
            case -3 -> {return ResponseEntity.status(400).body(new ApiResponse("not a job seeker"));}
            default -> {return ResponseEntity.status(400).body(new ApiResponse("no application found"));}
        }
    }

    @DeleteMapping("/withdraw-application/{applicationID}/{userID}")
    public ResponseEntity<?> deleteJob(@PathVariable Integer applicationID, @PathVariable Integer userID){

        int status = jobApplicationService.deleteJobApplication(applicationID, userID);
        switch (status){
            case 1 -> {return ResponseEntity.status(200).body(new ApiResponse("job application updated successfully"));}
            case -1 -> {return ResponseEntity.status(400).body(new ApiResponse("no user found"));}
            case -3 -> {return ResponseEntity.status(400).body(new ApiResponse("not a job seeker"));}
            default -> {return ResponseEntity.status(400).body(new ApiResponse("no application found"));}
        }
    }
}
