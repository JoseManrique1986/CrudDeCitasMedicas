package com.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "Pacientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @Column(name = "nombre", nullable = false, length = 120)
  private String nombre;

  @Column(name = "dni", nullable = false, length = 15)
  private String dni;

  @Column(name = "fecha_nacimiento", nullable = false)
  private LocalDate fechaNacimiento;

  @Column(name = "telefono", nullable = false, length = 20)
  private String telefono;

  @Column(name = "correo", nullable = false, length = 150)
  private String correo;

  @Column(name = "activo", nullable = false)
  private Boolean activo;
}
