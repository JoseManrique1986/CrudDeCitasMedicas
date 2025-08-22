package com.Service;

import com.Exception.NotFoundException;
import com.Model.Cita;
import com.Model.Doctor;
import com.Model.Paciente;
import com.Repository.CitaRepository;
import com.Repository.DoctorRepository;
import com.Repository.PacienteRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

class CitaServiceTest {

  @Test
  void crear_ok_con_builder() {
    CitaRepository citaRepo = mock(CitaRepository.class);
    PacienteRepository pacRepo = mock(PacienteRepository.class);
    DoctorRepository docRepo = mock(DoctorRepository.class);

    Paciente pac = new Paciente(); pac.setId(1L);
    Doctor doc = new Doctor(); doc.setId(1);

    when(pacRepo.findById(1L)).thenReturn(Optional.of(pac));
    when(docRepo.findById(1)).thenReturn(Optional.of(doc));
    when(citaRepo.save(any(Cita.class))).thenAnswer(i -> i.getArgument(0));

    CitaService service = new CitaService(citaRepo, pacRepo, docRepo);

    Cita c = service.crear(1L, 1, LocalDate.now().plusDays(1),
        LocalTime.of(10, 0), "PROGRAMADA", "Primera visita", true);

    assertNotNull(c);
    assertEquals("PROGRAMADA", c.getEstado());
    assertEquals(pac, c.getPaciente());
    assertEquals(doc, c.getDoctor());
  }

  @Test
  void crear_fail_hora_fuera_rango() {
    CitaRepository citaRepo = mock(CitaRepository.class);
    PacienteRepository pacRepo = mock(PacienteRepository.class);
    DoctorRepository docRepo = mock(DoctorRepository.class);

 
    when(pacRepo.findById(1L)).thenReturn(Optional.of(new Paciente()));
    Doctor d = new Doctor(); d.setId(1);
    when(docRepo.findById(1)).thenReturn(Optional.of(d));

    CitaService service = new CitaService(citaRepo, pacRepo, docRepo);

    assertThrows(IllegalArgumentException.class, () ->
        service.crear(1L, 1, LocalDate.now().plusDays(1),
            LocalTime.of(6,59), "PROGRAMADA", null, true));
  }

  @Test
  void crear_fail_paciente_no_existe() {
    CitaService service = new CitaService(
        mock(CitaRepository.class), mock(PacienteRepository.class), mock(DoctorRepository.class));

    assertThrows(NotFoundException.class, () ->
        service.crear(99L, 1, LocalDate.now().plusDays(1),
            LocalTime.of(10,0), "PROGRAMADA", null, true));
  }

  @Test
  void crear_fail_doctor_no_existe() {
    CitaRepository citaRepo = mock(CitaRepository.class);
    PacienteRepository pacRepo = mock(PacienteRepository.class);
    DoctorRepository docRepo = mock(DoctorRepository.class);

    when(pacRepo.findById(1L)).thenReturn(Optional.of(new Paciente()));
    when(docRepo.findById(99)).thenReturn(Optional.empty());

    CitaService service = new CitaService(citaRepo, pacRepo, docRepo);

    assertThrows(NotFoundException.class, () ->
        service.crear(1L, 99, LocalDate.now().plusDays(1),
            LocalTime.of(10,0), "PROGRAMADA", null, true));
  }


}
