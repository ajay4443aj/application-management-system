package com.example.appmanagement.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.appmanagement.Entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}