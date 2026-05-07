package com.example.backenddemo.controller;

import java.net.InetAddress;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.backenddemo.entity.StudentData;
import com.example.backenddemo.service.StudentService;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/save")
    public StudentData save(@RequestBody StudentData data) {
        return service.save(data);
    }

    @GetMapping("/fetch")
    public List<StudentData> fetch() {
        return service.fetchAll();
    }
    
    @GetMapping("/instance")
    public String instance() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "Unable to get hostname";
        }
    }
}