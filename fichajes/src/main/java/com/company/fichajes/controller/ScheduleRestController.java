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
import com.company.fichajes.model.Schedule;
import com.company.fichajes.services.IScheduleService;
import com.company.response.ClockingResponseRest;
import com.company.response.ScheduleResponseRest;

@CrossOrigin(origins = {"http://localhost:4200"})
@RestController
@RequestMapping("/api/v1")
public class ScheduleRestController {
	
	@Autowired
	private IScheduleService service;
	
	@GetMapping("/schedule") 
	public ResponseEntity<ScheduleResponseRest> searchSchedule(){
		ResponseEntity<ScheduleResponseRest> response = service.search();
		return response;
	}

	@GetMapping("/schedule/{id}") 
	public ResponseEntity<ScheduleResponseRest> searchScheduleById(@PathVariable Long id){
		ResponseEntity<ScheduleResponseRest> response = service.searchById(id);
		return response;
	}

	@PostMapping("/schedule") // dominio/api/v1/schedule 
	public ResponseEntity<ScheduleResponseRest> save(@RequestBody Schedule schedule){ // Falta las validaciones BindingResult, ver EmployeesController
		ResponseEntity<ScheduleResponseRest> response = service.save(schedule);
		return response;
	}

	@PutMapping("/schedule/{id}")
	public ResponseEntity<ScheduleResponseRest> update(@RequestBody Schedule clock, @PathVariable Long id){
		ResponseEntity<ScheduleResponseRest> response = service.update(clock, id); // Falta las validaciones BindingResult, ver EmployeesController
		return response;
	}
	
	@DeleteMapping("/schedule/{id}")
	public ResponseEntity<ScheduleResponseRest> deleteById(@PathVariable Long id){
		ResponseEntity<ScheduleResponseRest> response = service.deleteById(id);
		return response;
	}
}