package com.Controller;

import com.DTO.CitaDTO;
import com.Model.Cita;
import com.Service.CitaService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/citas")
public class CitaController {

  private final CitaService service;

  public CitaController(CitaService service){
    this.service = service;
  }

  @PostMapping
  public CitaDTO crear(@RequestBody CitaDTO dto){
    Cita c = service.crear(
      dto.getPacienteId(),
      dto.getDoctorId(),
      LocalDate.parse(dto.getFecha()),
      LocalTime.parse(dto.getHora()),
      dto.getEstado(),
      dto.getNotas(),
      dto.getActivo()
    );
    return toDto(c);
  }

  @GetMapping
  public List<CitaDTO> listar(){
    return service.listar().stream().map(this::toDto).collect(Collectors.toList());
  }

  @GetMapping("/{id}")
  public CitaDTO obtener(@PathVariable Long id){
    return toDto(service.obtener(id));
  }

  @PutMapping("/{id}")
  public CitaDTO actualizar(@PathVariable Long id, @RequestBody CitaDTO dto){
    LocalDate f = (dto.getFecha() != null) ? LocalDate.parse(dto.getFecha()) : null;
    LocalTime h = (dto.getHora() != null) ? LocalTime.parse(dto.getHora()) : null;
    Cita updated = service.actualizar(id, f, h, dto.getEstado(), dto.getNotas());
    return toDto(updated);
  }

  @DeleteMapping("/{id}")
  public void eliminar(@PathVariable Long id){
    service.eliminar(id);
  }

  // ---- mapper simple ----
  private CitaDTO toDto(Cita c){
    CitaDTO d = new CitaDTO();
    d.setId(c.getId());
    d.setPacienteId(c.getPaciente().getId());
    d.setDoctorId(c.getDoctor().getId());
    d.setFecha(c.getFecha().toString());
    d.setHora(c.getHora().toString());
    d.setEstado(c.getEstado());
    d.setNotas(c.getNotas());
    d.setActivo(c.getActivo());
    return d;
  }
}
