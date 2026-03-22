package com.pmp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pmp.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>
{
	 Optional<Student> findByName(String name);
}
