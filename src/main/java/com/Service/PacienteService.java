package com.Service;

import com.Exception.NotFoundException;
import com.Model.Paciente;
import com.Repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PacienteService {

  private final PacienteRepository repo;
  public PacienteService(PacienteRepository repo){ this.repo = repo; }

  public Paciente crear(Paciente p){ return repo.save(p); }
  public List<Paciente> listar(){ return repo.findAll(); }

  public Paciente obtener(Long id){
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Paciente no encontrado"));
  }

  public Paciente actualizar(Long id, Paciente p){
    Paciente db = obtener(id);
    db.setNombre(p.getNombre());
    db.setDni(p.getDni());
    db.setFechaNacimiento(p.getFechaNacimiento());
    db.setTelefono(p.getTelefono());
    db.setCorreo(p.getCorreo());
    db.setActivo(p.getActivo());
    return repo.save(db);
  }

  public void eliminar(Long id){
    if(!repo.existsById(id)) throw new NotFoundException("Paciente no encontrado");
    repo.deleteById(id);
  }
}
