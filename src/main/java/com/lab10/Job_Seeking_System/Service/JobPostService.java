package com.lab10.Job_Seeking_System.Service;

import com.lab10.Job_Seeking_System.Model.JobPost;
import com.lab10.Job_Seeking_System.Model.User;
import com.lab10.Job_Seeking_System.Repository.JobPostRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {
    private final JobPostRepository jobs;
    private final UserService userService;

    public List<JobPost> getJobPosts(){
        return jobs.findAll();
    }

    public int createJobPost(Integer userID, JobPost job){
        if(getJobPostByID(job.getId()) != null ){
            return 0; // job post was created before
        }
        String role = userService.getUserById(userID).getRole();
        if(userService.isEmployer(role)){
            jobs.save(job);
            return 1;
        }
        return -1; // can't post a job

    }

    public int updateJobPost(Integer id, Integer userID, JobPost job){
        JobPost j = getJobPostByID(id);
        if(j != null){
            String role = userService.getUserById(userID).getRole();
            if(userService.isEmployer(role)){
                j.setLocation(job.getLocation());
                j.setDescription(job.getDescription());
                j.setPostingDate(job.getPostingDate());
                j.setSalary(job.getSalary());
                j.setTitle(job.getTitle());
                jobs.save(j);
                return 1;
            }

            return -1; // job was found but user don't have a permission to change
        }

        return -2; // job post not found
    }

    public int deleteJobPost(Integer id, Integer userID){
        JobPost j = getJobPostByID(id);
        if(j != null){
            String role = userService.getUserById(userID).getRole();
            if(userService.isEmployer(role)) {
                jobs.delete(j);
                return 1;
            }
            return -1;
        }

        return -2; // job post not found
    }

    public JobPost getJobPostByID(Integer id){
        return jobs.findAll().stream().filter(e-> e.getId().equals(id)).findFirst().orElse(null);
    }
}
