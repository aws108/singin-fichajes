package com.company.fichajes.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.fichajes.dao.IEmployeesDao;
import com.company.fichajes.model.Employees;
import com.company.response.EmployeesResponseRest;

@Service
public class EmployeesServicesImpl implements IEmployeesService{
	
	@Autowired
	private IEmployeesDao employeesDao; // asi se accede a la BD, y dentro de search se pueden llamar a metodos CRUD

	@Override
	@Transactional(readOnly =true) // se maneja como a transacion, si no funciona, no hace nada, no hara cambios
	public ResponseEntity<EmployeesResponseRest> search() { // viene de la interfaz IEmployeesService
		EmployeesResponseRest response = new EmployeesResponseRest(); // response esta vacio, solo se instancia
		try {
			List<Employees> employees = (List<Employees>) employeesDao.findAll(); // trae todos los employees
			response.getEmployeesResponse().setEmployees(employees); // llenar la lista de empleados con los empleados devueltos
			response.setMetadata("Respuesta ok", "200", "Respuesta exitosa");
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Respuesta fallida");
			return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.OK);
	}

}
