package com.company.fichajes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.fichajes.model.Clocking;
import com.company.fichajes.services.IClockingService;
import com.company.response.ClockingResponseRest;
import com.company.response.EmployeesResponseRest;

@CrossOrigin(origins = {"http://localhost:4200"})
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
	
	@PostMapping("/clocking") // dominio/api/v1/clocking
	public ResponseEntity<ClockingResponseRest> save(@RequestBody Clocking clock){ // Falta las validaciones BindingResult, ver EmployeesController
		ResponseEntity<ClockingResponseRest> response = service.save(clock);
		return response;
	}
	
	@PutMapping("/clocking/{id}") // Falta las validaciones BindingResult, ver EmployeesController
	public ResponseEntity<ClockingResponseRest> update(@RequestBody Clocking clock, @PathVariable Long id){
		ResponseEntity<ClockingResponseRest> response = service.update(clock, id);
		return response;
	}
	
	@DeleteMapping("/clocking/{id}")
	public ResponseEntity<ClockingResponseRest> deleteById(@PathVariable Long id){
		ResponseEntity<ClockingResponseRest> response = service.deleteById(id);
		return response;
	}
}