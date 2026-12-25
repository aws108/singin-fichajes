package com.company.fichajes.model;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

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
@Table(name="schedule")
public class Schedule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Delega el autoincremento a la propia columna de la BD
	private Long id;
	
	@NotEmpty
	@ManyToOne //Muchos horarios a un empleado
	@JoinColumn(name = "employee_id", nullable = false)
	@JsonBackReference // se ignora al convertir a JSON para evitar el bucle. Siempre relación padre e hijo
	private Employees employee;

	@NotEmpty
	@Column(nullable = false)
	private LocalTime startTime;
	
	@NotEmpty
	@Column(nullable = false)
	private LocalTime endTime;

	@NotEmpty
	@Column(nullable = false)
	private Integer lunchDuration;
	
	@NotEmpty
	@Column(nullable = false)
	private String weekDays;
}
