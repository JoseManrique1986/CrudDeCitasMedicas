package com.Model;



import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Doctores")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "nombre_doctor", nullable = false, length = 120)
	private String nombre_doctor;
	
	@Column(name = "dni", nullable = false, length = 8)
	private String dni;
	
	@Column(name = "fechanacimiento", nullable = false, length = 10)
	private LocalDate fechaNacimiento;
	
	@Column(name = "telefono", nullable = false, length = 9)
	private String telefono;
	
	@Column(name = "email", nullable = false, length = 100)
	private String email;	
	
	@Column(name = "activo", nullable = false)
	private Boolean activo;
}
