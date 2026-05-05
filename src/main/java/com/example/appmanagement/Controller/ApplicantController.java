package com.example.appmanagement.Controller;


import com.example.appmanagement.Dto.ApplicantResponseDTO;
import com.example.appmanagement.Entity.Applicant;
import com.example.appmanagement.Service.ApplicantService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/applicants")
public class ApplicantController {

    private final ApplicantService service;

    public ApplicantController(ApplicantService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Applicant> create(@RequestBody Applicant applicant) {

        Applicant createApplicant = service.save(applicant);
        HttpHeaders header = new HttpHeaders();
        header.add("Info","Create New Applicant");

        /*

        ResponseEntity entity = new ResponseEntity(createApplicant,header, HttpStatus.CREATED);

        return entity;

         */

        return ResponseEntity.status(HttpStatus.OK).headers(header).body(createApplicant);

    }

//    @GetMapping
//    public List<Applicant> getAll() {
//        return service.findAll();
//    }

    @GetMapping
    public List<ApplicantResponseDTO> getAll() {
        return service.findAll();
    }



    /*

    @GetMapping
    public List<Applicant> getApplicantsByStatus(@RequestParam String status)
    {
//       return  service.getApplicantByStatus(status);
        return new ArrayList<>();
    }

    @GetMapping
    public List<Applicant> getApplicantsByPagenation(@RequestParam String page, @RequestParam String size)
    {
      Page<Applicant>  applicantPage = service.getAllApplicantsWithPagenation(page,size);

      return RE.status(Https.ok)..header("X-Total-Count", String.valueOf(applicantPage.getTotalElements()))
            .header("X-Total-Pages", String.valueOf(applicantPage.getTotalPages()))
            .header("X-Page-Number", String.valueOf(page))
            .header("X-Page-Size", String.valueOf(size))
            .body(userPage.getContent());
    }


     */

}