package com.example.appmanagement.Controller;

import com.example.appmanagement.Entity.Applicant;
import com.example.appmanagement.Entity.Job;
import com.example.appmanagement.Service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job) {
        Job createdJob = jobService.createJob(job);
        return ResponseEntity.ok(createdJob);
    }

    // Get all jobs
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        List<Job> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }

//    // Get job by id
//    @GetMapping("/{id}")
//    public ResponseEntity<Job> getJobById(@PathVariable Long id) {
//        Job job = jobService.getJobById(id);
//        return ResponseEntity.ok(job);
//    }

    // Assign job to applicant
//    @PostMapping("/add-job-to-applicant")
//    public ResponseEntity<Applicant> addJobToApplicant(
//            @RequestParam Long applicantId,
//            @RequestParam Long jobId
//    ) {
//        Applicant updatedApplicant = jobService.addJobToApplicant(applicantId, jobId);
//        return ResponseEntity.ok(updatedApplicant);
//    }


    @PostMapping("/add-job-to-applicant")
    public ResponseEntity<String> addJobToApplicant(
            @RequestParam Long applicantId,
            @RequestParam Long jobId) {

        jobService.addJobToApplicant(applicantId, jobId);
        return ResponseEntity.ok("Job assigned successfully");
    }
}