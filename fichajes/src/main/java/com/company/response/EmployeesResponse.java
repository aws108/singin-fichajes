package com.company.response;

import java.util.List;

import com.company.fichajes.model.Employees;

import lombok.Data;

@Data // me ahorro getters y setters
public class EmployeesResponse {
	private List<Employees> employees;
}
