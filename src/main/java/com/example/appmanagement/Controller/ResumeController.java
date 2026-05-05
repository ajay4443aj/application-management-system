package com.example.appmanagement.Controller;


import com.example.appmanagement.Entity.Resume;
import com.example.appmanagement.Service.ResumeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resumes")
public class ResumeController {

    private final ResumeService service;

    public ResumeController(ResumeService service) {
        this.service = service;
    }

    @PostMapping("/{applicantId}/resume")
    public Resume create(@PathVariable Long applicantId, @RequestBody Resume resume) {
        return service.save(applicantId,resume);
    }

    @GetMapping
    public List<Resume> getAll() {
        return service.findAll();
    }
}
