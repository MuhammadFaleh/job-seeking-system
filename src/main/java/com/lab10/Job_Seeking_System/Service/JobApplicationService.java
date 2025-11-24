package com.lab10.Job_Seeking_System.Service;

import com.lab10.Job_Seeking_System.Model.JobApplication;
import com.lab10.Job_Seeking_System.Model.JobPost;
import com.lab10.Job_Seeking_System.Model.User;
import com.lab10.Job_Seeking_System.Repository.JobApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {
    private final JobPostService jobPostService;
    private final UserService userService;

    private final JobApplicationRepository jobApplications;

    public List<JobApplication> getJobApplications(){
        return jobApplications.findAll();
    }

    public int createJobApplications(JobApplication jobApplication){
        if(getJobApplicationByID(jobApplication.getId()) != null ){
            return 0; // job post was created before
        }
        User u = userService.getUserById(jobApplication.getUserID());
        if( u != null){
            if(jobPostService.getJobPostByID(jobApplication.getJobPostID()) !=null){
                if(!userService.isEmployer(u.getRole())){
                    jobApplications.save(jobApplication);
                    return 1;
                }
                return -3; // not job_seeker
            }
            return -2; // no job

        }
        return -1; // no user found
    }

    public int updateJobApplication(Integer id, JobApplication jobApplication){
        JobApplication j = getJobApplicationByID(id);
        if(j != null){
            User u = userService.getUserById(jobApplication.getUserID());
            if( u !=null){
                if(jobPostService.getJobPostByID(jobApplication.getJobPostID()) !=null){
                    if(!userService.isEmployer(u.getRole())){
                        j.setJobPostID(jobApplication.getJobPostID());
                        j.setUserID(jobApplication.getUserID());
                        jobApplications.save(j);
                        return 1;
                    }
                    return -1; // user not found
                }
                return -2; //job not found
            }

            return -3; // job was found but user don't have a permission to change
        }

        return -4; // job application not found
    }

    public int deleteJobApplication(Integer id, Integer userId){
        JobApplication j = getJobApplicationByID(id);
        if(j != null){
            User u = userService.getUserById(userId);
            if(u != null){
                if(!userService.isEmployer(u.getRole()) && j.getUserID().equals(userId)){
                    jobApplications.delete(j);
                    return 1;
                }
                    return -3;
            }
            return -1;

        }
            return -4;
        }


    public JobApplication getJobApplicationByID(Integer id){
        return jobApplications.findAll().stream().filter(e-> e.getId().equals(id)).findFirst().orElse(null);
    }
}
