package com.pmp.CustomUserrr;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.pmp.Entity.Student;
import com.pmp.repository.StudentRepository;

@Service
public class CustomUser implements UserDetailsService
{
	@Autowired
	StudentRepository studentRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		Optional<Student> byName = studentRepository.findByName(username);
		
		Student student = byName.get();
		System.out.println(student.getName() );
		System.out.println(student.getPassword() );
		System.out.println(student.getRole() );
		System.out.println(  "=========================");
		
		return User.withUsername(student.getName() )
				.password(student.getPassword() )
				.roles(student.getRole() )
				.build();
	}

}
