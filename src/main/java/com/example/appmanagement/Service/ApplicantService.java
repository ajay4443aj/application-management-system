package com.example.appmanagement.Service;


import com.example.appmanagement.Dto.ApplicantResponseDTO;
import com.example.appmanagement.Dto.ApplicationDTO;
import com.example.appmanagement.Dto.JobDTO;
import com.example.appmanagement.Dto.ResumeDTO;
import com.example.appmanagement.Entity.Applicant;
import com.example.appmanagement.Entity.Application;
import com.example.appmanagement.Entity.Resume;
import com.example.appmanagement.Repository.ApplicantRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ApplicantService {

    private final ApplicantRepository repo;

    public ApplicantService(ApplicantRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Applicant save(Applicant applicant) {
        Resume resume = applicant.getResume();
        List<Application> applications = applicant.getApplications();

        if (resume != null) {
            resume.setApplicant(applicant);
        }

        if (applications != null) {
            for (Application application : applications) {
                application.setApplicant(applicant);
            }
        }

        return repo.save(applicant);
    }

    public List<ApplicantResponseDTO> findAll() {
        return repo.findAll().stream()
                .map(this::mapToDTO)
                .toList();
    }

    private ApplicantResponseDTO mapToDTO(Applicant applicant) {

        ApplicantResponseDTO dto = new ApplicantResponseDTO();
        dto.setId(applicant.getId());
        dto.setName(applicant.getName());
        dto.setEmail(applicant.getEmail());
        dto.setPhoneNo(applicant.getPhoneNo());

        // Resume mapping
        if (applicant.getResume() != null) {
            ResumeDTO resumeDTO = new ResumeDTO();
            resumeDTO.setId(applicant.getResume().getId());
            resumeDTO.setContent(applicant.getResume().getContent());
            dto.setResume(resumeDTO);
        }

        // Applications mapping
        if (applicant.getApplications() != null) {
            List<ApplicationDTO> appDTOs = applicant.getApplications().stream()
                    .map(app -> {
                        ApplicationDTO a = new ApplicationDTO();
                        a.setId(app.getId());
                        a.setPosition(app.getPosition());
                        a.setStatus(app.getStatus());
                        return a;
                    })
                    .toList();
            dto.setApplications(appDTOs);
        }

        // Jobs mapping (NEW)
        if (applicant.getJobs() != null) {
            List<JobDTO> jobDTOs = applicant.getJobs().stream()
                    .map(job -> {
                        JobDTO j = new JobDTO();
                        j.setId(job.getId());
                        j.setTitle(job.getTitle());
                        j.setDescription(job.getDescription());
                        return j;
                    })
                    .toList();
            dto.setJobs(jobDTOs);
        }

        return dto;
    }
}


//@Service
//public class ApplicantService {
//
//    private final ApplicantRepository repo;
//
//    public ApplicantService(ApplicantRepository repo) {
//        this.repo = repo;
//    }
//
//    public Applicant save(Applicant applicant) {
//        Resume resume = applicant.getResume();
//        List<Application> applications = applicant.getApplications();
//        if (resume!= null)
//        {
//            resume.setApplicant(applicant);
//        }
//        if (applications!=null) {
//            for (Application application : applications) {
//                application.setApplicant(applicant);
//            }
//        }
//        return repo.save(applicant);
//    }

//    public List<Applicant> findAll() {
//        return repo.findAll();
//    }
//}