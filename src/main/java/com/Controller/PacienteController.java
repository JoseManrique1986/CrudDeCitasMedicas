package com.Controller;

import com.DTO.PacienteDTO;
import com.Model.Paciente;
import com.Service.PacienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

  private final PacienteService service;
  public PacienteController(PacienteService service){ this.service = service; }

  @PostMapping
  public PacienteDTO crear(@RequestBody PacienteDTO dto){
    Paciente creado = service.crear(toEntity(dto));
    return toDto(creado);
  }

  @GetMapping
  public List<PacienteDTO> listar(){
    return service.listar().stream().map(this::toDto).collect(Collectors.toList());
  }

  @GetMapping("/{id}")
  public PacienteDTO obtener(@PathVariable Long id){
    return toDto(service.obtener(id));
  }

  @PutMapping("/{id}")
  public PacienteDTO actualizar(@PathVariable Long id, @RequestBody PacienteDTO dto){
    Paciente actualizado = service.actualizar(id, toEntity(dto));
    return toDto(actualizado);
  }

  @DeleteMapping("/{id}")
  public void eliminar(@PathVariable Long id){
    service.eliminar(id);
  }

  // --- mapeos simples ---
  private PacienteDTO toDto(Paciente p){
    PacienteDTO d = new PacienteDTO();
    d.setId(p.getId());
    d.setNombre(p.getNombre());
    d.setDni(p.getDni());
    d.setFechaNacimiento(p.getFechaNacimiento());
    d.setTelefono(p.getTelefono());
    d.setCorreo(p.getCorreo());
    d.setActivo(p.getActivo());
    return d;
  }
  private Paciente toEntity(PacienteDTO d){
    Paciente p = new Paciente();
    p.setId(d.getId());
    p.setNombre(d.getNombre());
    p.setDni(d.getDni());
    p.setFechaNacimiento(d.getFechaNacimiento());
    p.setTelefono(d.getTelefono());
    p.setCorreo(d.getCorreo());
    p.setActivo(d.getActivo());
    return p;
  }
}
