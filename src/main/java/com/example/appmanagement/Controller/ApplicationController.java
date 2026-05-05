package com.example.appmanagement.Controller;


import com.example.appmanagement.Entity.Application;
import com.example.appmanagement.Entity.Resume;
import com.example.appmanagement.Service.ApplicationService;
import com.example.appmanagement.Service.ResumeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @PostMapping("/{applicantId}")
    public Application create(@PathVariable Long applicantId, @RequestBody Application application) {
        return service.save(applicantId,application);
    }

    @GetMapping
    public List<Application> getAll() {
        return service.findAll();
    }
}
