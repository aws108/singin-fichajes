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

import com.company.fichajes.model.Employees;
import com.company.fichajes.services.IEmployeesService;
import com.company.response.EmployeesResponseRest;

@CrossOrigin(origins = {"http://localhost:4200"}) // CORS, permitir que las peticiones que vengan de ahí pueda consumir el servicio
@RestController
@RequestMapping("/api/v1")
public class EmployeesRestController { // Es el endpoint, la URL a la que el frontend llama
	
	@Autowired
	private IEmployeesService service;
	
	@GetMapping("/employees") // dominio/api/v1/employees
	public ResponseEntity<EmployeesResponseRest> searchEmployees(){
		ResponseEntity<EmployeesResponseRest> response = service.search();
		return response;
	}

	@GetMapping("/employees/{id}") // dominio/api/v1/employees/id
	public ResponseEntity<EmployeesResponseRest> searchEmployeesById(@PathVariable Long id){
		ResponseEntity<EmployeesResponseRest> response = service.searchById(id);
		return response;
	}
	
	@PostMapping("/employees") // dominio/api/v1/employees
	public ResponseEntity<EmployeesResponseRest> save(@RequestBody Employees employees){
		ResponseEntity<EmployeesResponseRest> response = service.save(employees);
		return response;
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<EmployeesResponseRest> update(@RequestBody Employees employees, @PathVariable Long id){
		ResponseEntity<EmployeesResponseRest> response = service.update(employees, id);
		return response;
	}
	
	@DeleteMapping("/employees/{id}")
	public ResponseEntity<EmployeesResponseRest> deleteById(@PathVariable Long id){
		ResponseEntity<EmployeesResponseRest> response = service.deleteById(id);
		return response;
	}
}


//Peticion del frontend (Angular)
//   │
//   ▼
//Controller (endpoint)
//   │ llama a
//   ▼
//Service (EmployeesServiceImpl)
//   │ llama a
//   ▼
//DAO (IEmployeesDao) Tiene los metodos del CRUD
//   │ consulta
//   ▼
//Base de datos MySQL