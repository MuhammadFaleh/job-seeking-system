package com.lab10.Job_Seeking_System.Repository;

import com.lab10.Job_Seeking_System.Model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, Integer> {
}
