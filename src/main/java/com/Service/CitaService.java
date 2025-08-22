package com.Service;

import com.Exception.NotFoundException;
import com.Model.*;
import com.Repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service 
@Transactional
public class CitaService {

  private final CitaRepository citaRepo;
  private final PacienteRepository pacienteRepo;
  private final DoctorRepository doctorRepo;

  public CitaService(CitaRepository c, PacienteRepository p, DoctorRepository d){
    this.citaRepo = c; this.pacienteRepo = p; this.doctorRepo = d;
  }

  public Cita crear(Long pacienteId, Integer doctorId, LocalDate fecha, LocalTime hora,
                    String estado, String notas, Boolean activo){

    Paciente paciente = pacienteRepo.findById(pacienteId)
      .orElseThrow(() -> new NotFoundException("Paciente no encontrado"));
    Doctor doctor = doctorRepo.findById(doctorId)
      .orElseThrow(() -> new NotFoundException("Doctor no encontrado"));

    if(hora.isBefore(LocalTime.of(7,0)) || hora.isAfter(LocalTime.of(20,0))){
      throw new IllegalArgumentException("Hora fuera de horario (07:00-20:00)");
    }

    Cita c = new Cita.Builder()
      .paciente(paciente)
      .doctor(doctor)
      .fecha(fecha)
      .hora(hora)
      .estado(estado)
      .notas(notas)
      .activo(Boolean.TRUE.equals(activo))
      .build();

    return citaRepo.save(c);
  }

  public List<Cita> listar(){ return citaRepo.findAll(); }

  public Cita obtener(Long id){
    return citaRepo.findById(id).orElseThrow(() -> new NotFoundException("Cita no encontrada"));
  }

  public Cita actualizar(Long id, LocalDate fecha, LocalTime hora, String estado, String notas){
    Cita db = obtener(id);
    if(fecha != null) db.setFecha(fecha);
    if(hora != null) db.setHora(hora);
    if(estado != null && !estado.isBlank()) db.setEstado(estado);
    if(notas != null) db.setNotas(notas);
    return citaRepo.save(db);
  }

  public void eliminar(Long id){
    if(!citaRepo.existsById(id)) throw new NotFoundException("Cita no encontrada");
    citaRepo.deleteById(id);
  }
}
