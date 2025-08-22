package com.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class PacienteDTO {
  private Long id;
  
  private String nombre;
  
  private String dni;
  
  private LocalDate fechaNacimiento;
  
  private String telefono;
  
  private String correo;
  
  private Boolean activo;
}
