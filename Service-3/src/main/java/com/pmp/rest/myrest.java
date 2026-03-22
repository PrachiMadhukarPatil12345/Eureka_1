package com.pmp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class myrest 
{
	@GetMapping("/service3")
	public String wewlcome()
	{
		return " <h2> Welcome to service- 3 </h2> ";
	}
	
}
