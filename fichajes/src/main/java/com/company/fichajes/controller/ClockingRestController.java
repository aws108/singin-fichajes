package com.company.fichajes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.fichajes.services.IClockingService;
import com.company.response.ClockingResponseRest;
import com.company.response.EmployeesResponseRest;

@RestController
@RequestMapping("/api/v1")
public class ClockingRestController {
	
	@Autowired
	private IClockingService service;
	
	@GetMapping("/clocking")
	public ResponseEntity<ClockingResponseRest> searchClocking(){
		ResponseEntity<ClockingResponseRest> response = service.search();
		return response;
	}
	
	@GetMapping("/clocking/{id}")
	public ResponseEntity<ClockingResponseRest> searchClockingById(@PathVariable Long id){
		ResponseEntity<ClockingResponseRest> response = service.searchById(id);
		return response;
	}
}