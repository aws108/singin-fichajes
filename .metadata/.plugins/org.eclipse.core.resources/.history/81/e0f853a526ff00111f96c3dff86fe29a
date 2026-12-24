package com.company.fichajes.model;

import java.io.Serializable;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data // esto es lo que hace el guettter y el setter
@Entity
@Table(name="employees")
public class Employees implements Serializable{ // Representa una tabla en la BD

	private static final long serialVersionUID = -4310027227752446841L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Delega el autoincremento a la propia columna de la BD
	private Long id;

	@Column(nullable = false)
	private String name;
	private String surname;

	@Column(nullable = false)
	private String password;
	
	@Column(nullable = false)
	private String department;
	
	@JsonFormat(pattern = "dd/MM/yyyy")
	@Column(nullable = false)
	private LocalDate hireDate;
	
	@Column(nullable = false)
	private Integer lunchDuration;
	@Column(unique = true, nullable = false)
	private String mail;
	@Column(nullable = false)
	private String rol;
	@Column(nullable = false)
	private String schedule;
	@Column(nullable = false)
	private String active;
	
	// uso de lombok para evitar el codigo repetitivo de getters y setters
}


//┌──────────────────────┐       ┌──────────────────────┐
//│     EMPLOYEES        │       │      SCHEDULE        │
//├──────────────────────┤       ├──────────────────────┤
//│ id (PK)              │──1─N──│ id (PK)              │
//│ name                 │       │ employee_id (FK)     │
//│ surname              │       │ startTime            │
//│ mail (unique)        │       │ endTime              │
//│ role                 │       │ lunchDuration        │
//│ password             │       │ weekDays             │
//│ department           │       └──────────────────────┘
//│ hireDate             │
//│ lunchDuration        │       ┌──────────────────────┐
//│ active               │       │      CLOCKING        │
//│                      │       ├──────────────────────┤
//│                      │──1─N──│ id (PK)              │
//│                      │       │ employee_id (FK)     │
//│                      │       │ date                 │
//│                      │       │ time                 │
//│                      │       │ type                 │
//└──────────────────────┘       └──────────────────────┘
