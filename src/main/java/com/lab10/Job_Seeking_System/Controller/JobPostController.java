package com.lab10.Job_Seeking_System.Controller;

import com.lab10.Job_Seeking_System.Api.ApiResponse;
import com.lab10.Job_Seeking_System.Model.JobPost;
import com.lab10.Job_Seeking_System.Model.User;
import com.lab10.Job_Seeking_System.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/job-post")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;


    @GetMapping("/get-jobs")
    public ResponseEntity<?> getJobs(){
        return ResponseEntity.status(200).body(jobPostService.getJobPosts());
    }

    @PostMapping("/create-job/{userID}")
    public ResponseEntity<?> createJob(@PathVariable Integer userID, @RequestBody @Valid JobPost job, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        int status = jobPostService.createJobPost(userID, job);
        switch (status){
            case 1 -> {return ResponseEntity.status(200).body(new ApiResponse("job created successfully"));}
            case 0 -> {return ResponseEntity.status(400).body(new ApiResponse("job already exist"));}
            default -> {return ResponseEntity.status(400).body(new ApiResponse("only employer can post a job"));}
        }
    }

    @PutMapping("/update-job/{userID}/{jobID}")
    public ResponseEntity<?> updateJob(@PathVariable Integer userID, @PathVariable Integer jobID,@RequestBody @Valid JobPost job, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        int status = jobPostService.updateJobPost(jobID,userID, job);
        switch (status){
            case 1 -> {return ResponseEntity.status(200).body(new ApiResponse("job updated successfully"));}
            case -1 -> {return ResponseEntity.status(400).body(new ApiResponse("only employer can update a job"));}
            default -> {return ResponseEntity.status(400).body(new ApiResponse("job doesn't exist"));}
        }
    }

    @DeleteMapping("/delete-job/{userID}/{jobID}")
    public ResponseEntity<?> deleteJob(@PathVariable Integer userID, @PathVariable Integer jobID){

        int status = jobPostService.deleteJobPost(jobID,userID);
        switch (status){
            case 1 -> {return ResponseEntity.status(200).body(new ApiResponse("job deleted successfully"));}
            case -1 -> {return ResponseEntity.status(400).body(new ApiResponse("only employer can update a job"));}
            default -> {return ResponseEntity.status(400).body(new ApiResponse("job doesn't exist"));}
        }
    }

}
