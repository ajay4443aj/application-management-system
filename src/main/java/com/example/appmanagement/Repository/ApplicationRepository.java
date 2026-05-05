package com.example.appmanagement.Repository;


import com.example.appmanagement.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}