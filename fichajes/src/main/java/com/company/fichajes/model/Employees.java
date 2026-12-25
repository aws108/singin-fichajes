package com.company.fichajes.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data // esto es lo que hace el guettter y el setter
@Entity
@Table(name="employees")
public class Employees implements Serializable{ // Representa una tabla en la BD

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Delega el autoincremento a la propia columna de la BD
	private Long id;

	@NotEmpty // Bean Validation: Valida el dato antes de que llegue a la base de datos. Comprueba que no sea null ni vacío
	@Column(nullable = false)
	private String name;
	private String surname;

	@NotEmpty
	@Column(nullable = false)
	private String password;
	
	@NotEmpty
	@Column(nullable = false)
	private String department;
	
	@NotEmpty
	@JsonFormat(pattern = "dd/MM/yyyy")
	@Column(nullable = false)
	private LocalDate hireDate;
	
	@NotEmpty
	@Column(nullable = false)
	private Integer lunchDuration;
	
	@NotEmpty
	@Column(unique = true, nullable = false)
	private String mail;
	
	@NotEmpty
	@Column(nullable = false)
	private String rol;

	@NotEmpty
	@OneToMany(mappedBy = "employee")
	@JsonManagedReference // usar para el serializado entre padres e hijos siempre que haya un manyToOne o cualquier otro parecido
	private List<Schedule> schedules; // un empleado tiene muchos horarios
	
	@NotEmpty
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
