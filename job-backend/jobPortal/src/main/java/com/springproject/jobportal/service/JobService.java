package com.springproject.jobportal.service;


import com.springproject.jobportal.model.JobPost;
import com.springproject.jobportal.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepo repo;

    public void addJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public List<JobPost> getAllJobs() {
        return  repo.findAll();
    }

    public JobPost getJob(int i) {
       // int num = 10/0;
        return repo.findById(i).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public void deleteJob(int postId) {
        repo.deleteById(postId);
    }

    public void load() {
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(
                new JobPost(1, "Java Developer", "Must have good experience in core Java", 2, Arrays.asList("Java", "Servlet")),
                new JobPost(2, "Angular Developer", "Must have good experience in JavaScript", 4, Arrays.asList("JavaScript", "Angular")),
                new JobPost(3, "React Developer", "Must have good experience in JavaScript", 4, Arrays.asList("JavaScript", "React"))
        ));
        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
    }
}
