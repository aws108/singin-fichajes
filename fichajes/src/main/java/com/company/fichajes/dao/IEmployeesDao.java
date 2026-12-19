package com.company.fichajes.dao;
import org.springframework.data.repository.CrudRepository;
import com.company.fichajes.model.Employees;

public interface IEmployeesDao extends CrudRepository<Employees, Long>{ // Clase que tiene los métodos para acceder a los datos

}
