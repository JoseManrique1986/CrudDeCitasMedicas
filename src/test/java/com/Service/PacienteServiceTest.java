package com.Service;

import com.Exception.NotFoundException;
import com.Model.Paciente;
import com.Repository.PacienteRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PacienteServiceTest {

  @Test
  void obtener_ok() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);

    Paciente p = new Paciente();
    p.setId(1L);
    p.setNombre("Ana");
    when(repo.findById(1L)).thenReturn(Optional.of(p));

    Paciente r = service.obtener(1L);
    assertNotNull(r);
    assertEquals("Ana", r.getNombre());
  }

  @Test
  void obtener_notFound() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);
    when(repo.findById(99L)).thenReturn(Optional.empty());

    assertThrows(NotFoundException.class, () -> service.obtener(99L));
  }

  @Test
  void crear_ok() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);

    Paciente p = new Paciente();
    p.setNombre("Ana");
    p.setDni("12345678");
    p.setFechaNacimiento(LocalDate.of(1990,5,10));
    p.setTelefono("999888777");
    p.setCorreo("ana@example.com");
    p.setActivo(true);

    when(repo.save(any(Paciente.class))).thenAnswer(i -> {
      Paciente arg = i.getArgument(0);
      arg.setId(10L);
      return arg;
    });

    Paciente creado = service.crear(p);
    assertNotNull(creado.getId());
    assertEquals("Ana", creado.getNombre());
  }

  @Test
  void listar_ok() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);
    when(repo.findAll()).thenReturn(List.of(new Paciente(), new Paciente()));

    assertEquals(2, service.listar().size());
  }

  @Test
  void actualizar_ok() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);

    Paciente original = new Paciente();
    original.setId(1L);
    original.setNombre("Ana");
    original.setDni("12345678");
    original.setFechaNacimiento(LocalDate.of(1990,5,10));
    original.setTelefono("111");
    original.setCorreo("a@a.com");
    original.setActivo(true);

    when(repo.findById(1L)).thenReturn(Optional.of(original));
    when(repo.save(any(Paciente.class))).thenAnswer(i -> i.getArgument(0));

    Paciente cambios = new Paciente();
    cambios.setNombre("Ana P.");
    cambios.setDni("12345678");
    cambios.setFechaNacimiento(LocalDate.of(1990,5,10));
    cambios.setTelefono("222");
    cambios.setCorreo("ana@upd.com");
    cambios.setActivo(true);

    Paciente actualizado = service.actualizar(1L, cambios);
    assertEquals("Ana P.", actualizado.getNombre());
    assertEquals("222", actualizado.getTelefono());
    assertEquals("ana@upd.com", actualizado.getCorreo());
  }

  @Test
  void eliminar_ok() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);

    when(repo.existsById(1L)).thenReturn(true);
    service.eliminar(1L);

    verify(repo, times(1)).deleteById(1L);
  }

  @Test
  void eliminar_notFound() {
    PacienteRepository repo = mock(PacienteRepository.class);
    PacienteService service = new PacienteService(repo);

    when(repo.existsById(99L)).thenReturn(false);
    assertThrows(NotFoundException.class, () -> service.eliminar(99L));
  }
}
