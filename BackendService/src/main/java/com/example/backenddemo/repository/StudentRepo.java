package com.example.backenddemo.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backenddemo.entity.StudentData;

public interface StudentRepo extends JpaRepository<StudentData, Long> {
}