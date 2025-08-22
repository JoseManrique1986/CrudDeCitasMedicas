package com.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DoctorDTO {
	
  private Integer idDoctor;
  
  private String nombre_doctor;
  
  private String dni;
  
  private LocalDate fechaNacimiento;
  
  private String telefono;
  
  private String email;
  
  private Boolean activo;
}
