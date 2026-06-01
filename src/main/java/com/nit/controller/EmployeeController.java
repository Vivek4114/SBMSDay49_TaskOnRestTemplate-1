package com.nit.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.nit.bean.Employee;

@RestController
public class EmployeeController {

	final String url = "http://localhost:8765/emp/all";

	@Autowired
	RestTemplate restTemplate;

	@GetMapping("/emplist")
	public List<Employee> getAllEmployee() {

	 	Employee[] forObject = restTemplate.getForObject(url, Employee[].class);
	    return Arrays.asList(forObject);
	  }

}
