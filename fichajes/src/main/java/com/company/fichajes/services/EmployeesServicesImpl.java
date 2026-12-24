package com.company.fichajes.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
	
	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<EmployeesResponseRest> searchById(Long id) {
		EmployeesResponseRest response = new EmployeesResponseRest();
		List<Employees> list = new ArrayList<>();

		try {
			Optional<Employees> employees = employeesDao.findById(id); 
			if(employees.isPresent()) {
				list.add(employees.get());
				response.getEmployeesResponse().setEmployees(list);
				response.setMetadata("Respuesta ok", "200", "Empleado encontrado");
			} else {
				response.setMetadata("Respuesta fail", "404", "Empleado no encontrado");
				return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.NOT_FOUND);
			}
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al consultar por id");
			return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional // Aquí no puedo haber readOnly porque hay modificaciones en la BD
	public ResponseEntity<EmployeesResponseRest> save(Employees employees) {
		EmployeesResponseRest response = new EmployeesResponseRest(); // se trae el cuerpo de la respuesta
		List<Employees> list = new ArrayList<>();

		try {
			Employees employeeSaved = employeesDao.save(employees); // guarda el empleado en la BD y te devuelve el objeto guardado
			if(employeeSaved !=null) { // Si hay empleado
				list.add(employeeSaved); // añade el empleado en la lista
				response.getEmployeesResponse().setEmployees(list); // trae la lista de empleados de dentro de respuesta y mete lista de empleados dentro
				response.setMetadata("Respuesta ok", "200", "Empleado guardado");
			}else {
				response.setMetadata("Respuesta fail", "400", "Empleado no guardado");
				return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.BAD_REQUEST);
			}
		}catch(Exception e) {
			e.printStackTrace();
			response.setMetadata("Respuesta fail", "500", "Error al guardar el empleado");
			return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional
	public ResponseEntity<EmployeesResponseRest> update(Employees employees, Long id) { // actualizas por id
		EmployeesResponseRest response = new EmployeesResponseRest();
		List<Employees> list = new ArrayList<>();
		try {
			Optional<Employees> employeeSearchById = employeesDao.findById(id); // puede que esté o puede que no, es optional
			if(employeeSearchById.isPresent()) {
				// actualizar registro: Si existe, machaca cada campo del empleado encontrado con los valores que vienen por parámetro
				employeeSearchById.get().setName(employees.getName());
				employeeSearchById.get().setSurname(employees.getSurname());
				employeeSearchById.get().setPassword(employees.getPassword());
				employeeSearchById.get().setDepartment(employees.getDepartment());
				employeeSearchById.get().setHireDate(employees.getHireDate());
				employeeSearchById.get().setLunchDuration(employees.getLunchDuration());
				employeeSearchById.get().setMail(employees.getMail());
				employeeSearchById.get().setRol(employees.getRol());
				employeeSearchById.get().setActive(employees.getActive());
				
				Employees employeesToUpdate = employeesDao.save(employeeSearchById.get());
				if(employeesToUpdate!=null) {
					list.add(employeesToUpdate); 
					response.getEmployeesResponse().setEmployees(list); 
					response.setMetadata("Respuesta ok", "200", "Empleado actualizado");
				}else {
					response.setMetadata("Respuesta fail", "400", "Empleado no actualizado");
					return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.BAD_REQUEST);
				}
			} else {
				response.setMetadata("Respuesta fail", "404", "Empleado no encontrado");
				return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			response.setMetadata("Respuesta fail", "500", "Error al actualizar el empleado");
			return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional
	public ResponseEntity<EmployeesResponseRest> deleteById(Long id) {
		EmployeesResponseRest response = new EmployeesResponseRest(); 
		try {
			Optional<Employees> employee = employeesDao.findById(id); // optional porque no sabemos si el empleado seleccionado lo teemos
			if(employee.isPresent()) { // si existe
	            employeesDao.deleteById(id); // lo eliminamos
	            response.setMetadata("Respuesta ok", "200", "Empleado eliminado");
	        } else {
	            response.setMetadata("Respuesta fail", "404", "Empleado no encontrado");
	            return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.NOT_FOUND);
	        }
		}catch(Exception e) {
			response.setMetadata("Respuesta fail", "500", "Error al eliminar");
			return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<EmployeesResponseRest>(response, HttpStatus.OK);
	}

}

