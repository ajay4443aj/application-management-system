package com.example.appmanagement.Service;

import com.example.appmanagement.Entity.Applicant;
import com.example.appmanagement.Entity.Job;
import com.example.appmanagement.Repository.ApplicantRepository;
import com.example.appmanagement.Repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;
    private final ApplicantRepository applicantRepository;

    public JobService(JobRepository jobRepository, ApplicantRepository applicantRepository) {
        this.jobRepository = jobRepository;
        this.applicantRepository = applicantRepository;
    }

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public Applicant addJobToApplicant(Long applicantId, Long jobId) {

        Applicant applicant = applicantRepository.findById(applicantId)
                .orElseThrow(() -> new IllegalArgumentException("Applicant not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new IllegalArgumentException("Job not found"));

        applicant.getJobs().add(job);   // ✅ works now (session is open)
        return applicantRepository.save(applicant);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Job not found"));
    }
}