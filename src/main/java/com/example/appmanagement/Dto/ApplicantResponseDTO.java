package com.example.appmanagement.Dto;

import java.util.List;

public class ApplicantResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String phoneNo;
    private ResumeDTO resume;
    private List<ApplicationDTO> applications;
    private List<JobDTO> jobs;





    // getters & setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public ResumeDTO getResume() {
        return resume;
    }

    public void setResume(ResumeDTO resume) {
        this.resume = resume;
    }

    public List<ApplicationDTO> getApplications() {
        return applications;
    }

    public List<JobDTO> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobDTO> jobs) {
        this.jobs = jobs;
    }

    public void setApplications(List<ApplicationDTO> applications) {
        this.applications = applications;
    }
}