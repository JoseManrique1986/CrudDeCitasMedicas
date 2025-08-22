package com.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Citas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cita {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Long id;

  @Column(name = "fecha", nullable = false)
  private LocalDate fecha;

  @Column(name = "hora", nullable = false)
  private LocalTime hora;

  @Column(name = "estado", nullable = false, length = 30)
  private String estado; 

  @Column(name = "notas", length = 500)
  private String notas;

  @Column(name = "activo", nullable = false)
  private Boolean activo;
  

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "paciente_id", nullable = false)
  private Paciente paciente;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "doctor_id", nullable = false)
  private Doctor doctor;

  public static class Builder {
	    private Paciente paciente;
	    private Doctor doctor;
	    private LocalDate fecha;
	    private LocalTime hora;
	    private String estado = "PROGRAMADA";
	    private String notas;
	    private Boolean activo = true;

	    public Builder paciente(Paciente p){ this.paciente = p; return this; }
	    public Builder doctor(Doctor d){ this.doctor = d; return this; }
	    public Builder fecha(LocalDate f){ this.fecha = f; return this; }
	    public Builder hora(LocalTime h){ this.hora = h; return this; }
	    public Builder estado(String e){ this.estado = e; return this; }
	    public Builder notas(String n){ this.notas = n; return this; }
	    public Builder activo(Boolean a){ this.activo = a; return this; }

	    public Cita build() {
	      if (paciente == null) throw new IllegalArgumentException("Paciente obligatorio");
	      if (doctor == null) throw new IllegalArgumentException("Doctor obligatorio");
	      if (fecha == null) throw new IllegalArgumentException("Fecha obligatoria");
	      if (hora == null) throw new IllegalArgumentException("Hora obligatoria");
	      Cita c = new Cita();
	      c.paciente = this.paciente;
	      c.doctor = this.doctor;
	      c.fecha = this.fecha;
	      c.hora = this.hora;
	      c.estado = (this.estado == null || this.estado.isBlank()) ? "PROGRAMADA" : this.estado;
	      c.notas = this.notas;
	      c.activo = (this.activo != null) ? this.activo : true;
	      return c;
	    }
	 }
}