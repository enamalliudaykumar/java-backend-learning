package com.spring.jdbc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@GetMapping("Test")
	public String testMVC() {
		return "Hey Uday All will be good";
	}
	
	@GetMapping("SaveEmployee")
	public String saveemployee() {
		
		//jdbcTemplate.update("Insert INTO employee_details (EMPLOYEE_ID,EMPLOYEE_NAME,MOBILE_NUMBER)VALUES (?,?,?)" 1,"Uday Kumar","7993067914");
		String sql = "INSERT INTO employee_details (EMPLOYEE_ID, EMPLOYEE_NAME, MOBILE_NUMBER) VALUES (?, ?, ?)";

		jdbcTemplate.update(sql, 2, "Uday Kumar", "7999876543");
		return "Employee saved sucessfully";
	}

}
