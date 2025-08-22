package com.Service;

import com.Exception.NotFoundException;
import com.Model.Doctor;
import com.Repository.DoctorRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

class DoctorServiceTest {

  @Test
  void obtener_ok() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);

    Doctor d = new Doctor();
    d.setId(1);
    d.setNombre_doctor("Dr. Carlos");

    when(repo.findById(1)).thenReturn(Optional.of(d));

    Doctor r = service.obtener(1);
    assertNotNull(r);
    assertEquals("Dr. Carlos", r.getNombre_doctor());
  }

  @Test
  void obtener_notFound() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);
    when(repo.findById(99)).thenReturn(Optional.empty());

    assertThrows(NotFoundException.class, () -> service.obtener(99));
  }

  @Test
  void crear_ok() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);

    // entrada
    Doctor input = new Doctor();
    input.setNombre_doctor("Dr. Carlos");
    input.setDni("87654321");
    input.setFechaNacimiento(LocalDate.of(1980,1,15));
    input.setTelefono("987654321");
    input.setEmail("carlos@hosp.com");
    input.setActivo(true);
    
  
    Doctor persisted = new Doctor();
    persisted.setId(10);
    persisted.setNombre_doctor(input.getNombre_doctor());
    persisted.setDni(input.getDni());
    persisted.setFechaNacimiento(input.getFechaNacimiento());
    persisted.setTelefono(input.getTelefono());
    persisted.setEmail(input.getEmail());
    persisted.setActivo(input.getActivo());

    when(repo.save(any(Doctor.class))).thenReturn(persisted);

    Doctor creado = service.crear(input);
    assertEquals(10, creado.getId()); 
  }

  @Test
  void listar_ok() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);
    when(repo.findAll()).thenReturn(List.of(new Doctor(), new Doctor(), new Doctor()));
    assertEquals(3, service.listar().size());
  }

  @Test
  void actualizar_ok() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);

    Doctor original = new Doctor();
    original.setId(1);
    original.setNombre_doctor("Dr. C");
    original.setDni("87654321");
    original.setFechaNacimiento(LocalDate.of(1980,1,15));
    original.setTelefono("111");
    original.setEmail("c@c.com");
    original.setActivo(true);

    when(repo.findById(1)).thenReturn(Optional.of(original));
    when(repo.save(any(Doctor.class))).thenAnswer(i -> i.getArgument(0));

    Doctor cambios = new Doctor();
    cambios.setNombre_doctor("Dr. Carlos");
    cambios.setDni("87654321");
    cambios.setFechaNacimiento(LocalDate.of(1980,1,15));
    cambios.setTelefono("222");
    cambios.setEmail("carlos@upd.com");
    cambios.setActivo(true);

    Doctor actualizado = service.actualizar(1, cambios);
    assertEquals("Dr. Carlos", actualizado.getNombre_doctor());
    assertEquals("222", actualizado.getTelefono());
    assertEquals("carlos@upd.com", actualizado.getEmail());
  }

  @Test
  void eliminar_ok() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);

    when(repo.existsById(1)).thenReturn(true);
    service.eliminar(1);

    verify(repo, times(1)).deleteById(1);
  }

  @Test
  void eliminar_notFound() {
    DoctorRepository repo = mock(DoctorRepository.class);
    DoctorService service = new DoctorService(repo);

    when(repo.existsById(99)).thenReturn(false);
    assertThrows(NotFoundException.class, () -> service.eliminar(99));
  }
}
