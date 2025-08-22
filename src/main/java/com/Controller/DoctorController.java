package com.Controller;

import com.DTO.DoctorDTO;
import com.Model.Doctor;
import com.Service.DoctorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/doctores")
public class DoctorController {

  private final DoctorService service;
  public DoctorController(DoctorService service){ this.service = service; }

  @PostMapping
  public DoctorDTO crear(@RequestBody DoctorDTO dto){
    Doctor creado = service.crear(toEntity(dto));
    return toDto(creado);
  }

  @GetMapping
  public List<DoctorDTO> listar(){
    return service.listar().stream().map(this::toDto).collect(Collectors.toList());
  }

  @GetMapping("/{id}")
  public DoctorDTO obtener(@PathVariable int id){
    return toDto(service.obtener(id));
  }

  @PutMapping("/{id}")
  public DoctorDTO actualizar(@PathVariable int id, @RequestBody DoctorDTO dto){
    Doctor actualizado = service.actualizar(id, toEntity(dto));
    return toDto(actualizado);
  }

  @DeleteMapping("/{id}")
  public void eliminar(@PathVariable int id){
    service.eliminar(id);
  }

 
  private DoctorDTO toDto(Doctor d){
    DoctorDTO dto = new DoctorDTO();
    dto.setIdDoctor(d.getId());
    dto.setNombre_doctor(d.getNombre_doctor());
    dto.setDni(d.getDni());
    dto.setFechaNacimiento(d.getFechaNacimiento());
    dto.setTelefono(d.getTelefono());
    dto.setEmail(d.getEmail());
    dto.setActivo(d.getActivo());
    return dto;
  }
  private Doctor toEntity(DoctorDTO dto){
    Doctor d = new Doctor();
    d.setId(dto.getIdDoctor() != null ? dto.getIdDoctor() : 0);
    d.setNombre_doctor(dto.getNombre_doctor());
    d.setDni(dto.getDni());
    d.setFechaNacimiento(dto.getFechaNacimiento());
    d.setTelefono(dto.getTelefono());
    d.setEmail(dto.getEmail());
    d.setActivo(dto.getActivo());
    return d;
  }
}
