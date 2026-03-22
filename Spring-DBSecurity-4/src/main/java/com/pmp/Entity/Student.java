package com.pmp.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Student
{
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Id
	
	
	Integer id;
	
	@Column(unique=true)
	String name;
	
	String role;
	
	String password;
	
	String address;
	
	double marks;
}
