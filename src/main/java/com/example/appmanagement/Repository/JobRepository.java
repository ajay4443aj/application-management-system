package com.example.appmanagement.Repository;


import com.example.appmanagement.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}