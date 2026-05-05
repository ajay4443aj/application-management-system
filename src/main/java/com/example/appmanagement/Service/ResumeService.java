package com.example.appmanagement.Service;


import com.example.appmanagement.Entity.Applicant;
import com.example.appmanagement.Entity.Resume;
import com.example.appmanagement.Repository.ApplicantRepository;
import com.example.appmanagement.Repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeService {

    private final ResumeRepository repo;
    private final ApplicantRepository appRepo;

    public ResumeService(ResumeRepository repo, ApplicantRepository appRepo) {
        this.repo = repo;
        this.appRepo = appRepo;
    }

    public Resume save(Long applicantId,Resume resume) {

        Optional<Applicant> applicant = appRepo.findById(applicantId);
        if (applicant.isPresent()) {
            Applicant applicant1 = applicant.get();
            resume.setApplicant(applicant1);
            return repo.save(resume);
        }
        else {
            throw new RuntimeException("Applicant with given ID is not present!!");
        }
    }

    public List<Resume> findAll() {
        return repo.findAll();
    }
}