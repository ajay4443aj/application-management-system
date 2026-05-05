package com.example.appmanagement.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.appmanagement.Entity.Applicant;

public interface ApplicantRepository extends JpaRepository<Applicant, Long> {
}