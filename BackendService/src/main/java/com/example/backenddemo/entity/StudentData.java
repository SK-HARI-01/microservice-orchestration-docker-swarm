package com.example.backenddemo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class StudentData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String rollno;

    public String getName() {
		return name;
	}
	public String getRollno() {
		return rollno;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setRollno(String rollno) {
		this.rollno = rollno;
	}
}