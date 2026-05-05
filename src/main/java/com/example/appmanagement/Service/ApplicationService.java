package com.example.appmanagement.Service;


import com.example.appmanagement.Entity.Applicant;
import com.example.appmanagement.Entity.Application;
import com.example.appmanagement.Entity.Resume;
import com.example.appmanagement.Repository.ApplicantRepository;
import com.example.appmanagement.Repository.ApplicationRepository;
import com.example.appmanagement.Repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    private final ApplicationRepository repo;
    private final ApplicantRepository appRepo;

    public ApplicationService(ApplicationRepository repo, ApplicantRepository appRepo) {
        this.repo = repo;
        this.appRepo = appRepo;
    }

    public Application save(Long applicantId, Application application) {

        Optional<Applicant> applicant = appRepo.findById(applicantId);
        if (applicant.isPresent()) {
            Applicant applicant1 = applicant.get();
            application.setApplicant(applicant1);
            return repo.save(application);
        }
        else {
            throw new RuntimeException("Applicant with given ID is not present!!");
        }
    }

    public List<Application> findAll() {
        return repo.findAll();
    }
}