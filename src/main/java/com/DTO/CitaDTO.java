package com.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CitaDTO {
	
  private Long id;
  
  private Long pacienteId;
  
  private Integer doctorId;
  
  private String fecha;  
  
  private String hora;    
  
  private String estado;
  
  private String notas;
  
  private Boolean activo;
}
