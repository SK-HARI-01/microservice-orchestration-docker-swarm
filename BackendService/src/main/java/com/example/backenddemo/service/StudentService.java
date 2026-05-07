package com.example.backenddemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backenddemo.entity.StudentData;
import com.example.backenddemo.repository.StudentRepo;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public StudentData save(StudentData data) {
        return repo.save(data);
    }

    public List<StudentData> fetchAll() {
        return repo.findAll();
    }
}