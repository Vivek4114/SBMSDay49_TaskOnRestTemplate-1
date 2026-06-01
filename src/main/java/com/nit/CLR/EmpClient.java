package com.nit.CLR;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
 

@Component
public class EmpClient implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
 	  try {
	            RestTemplate rest1 = new RestTemplate();
	            String url = "http://localhost:8765/emp/all";
	            String response = rest1.getForObject(url, String.class);
	            System.out.println("Response: " + response);
	        } catch (Exception e) {
	            System.err.println("Employee service not available yet: " + e.getMessage());
	        }
	}
	
	

}
