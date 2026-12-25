package com.company.fichajes.model;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data // esto es lo que hace el guettter y el setter
@Entity
@Table(name="clocking")
public class Clocking { // fichajes
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Delega el autoincremento a la propia columna de la BD
	private Long id;

	@NotEmpty
	@ManyToOne // Muchos fichajes a un empleado
	@JoinColumn(name = "employee_id", nullable = false)
	private Employees employee;

	@NotEmpty
	@JsonFormat(pattern = "dd/MM/yyyy")
	@Column(nullable = false)
	private LocalDate date;
	
	@NotEmpty
	@Column(nullable = false)
	private LocalTime time;

	@NotEmpty
	@Column(nullable = false)
	private String type; // tipo de fichaje: entrada/salida

}
