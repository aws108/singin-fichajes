package com.company.fichajes.services;
import org.springframework.http.ResponseEntity;
import com.company.response.EmployeesResponseRest;

public interface IEmployeesService { // Es la capa entre el controlador (el endpoint) y el DAO (la base de datos)
	
	public ResponseEntity<EmployeesResponseRest> search();
	public ResponseEntity<EmployeesResponseRest> searchById(Long id);
}
