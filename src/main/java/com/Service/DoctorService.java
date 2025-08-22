package com.Service;

import com.Exception.NotFoundException;
import com.Model.Doctor;
import com.Repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class DoctorService {

  private final DoctorRepository repo;
  public DoctorService(DoctorRepository repo){ this.repo = repo; }

  public Doctor crear(Doctor d){ return repo.save(d); }
  public List<Doctor> listar(){ return repo.findAll(); }

  public Doctor obtener(int id){
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Doctor no encontrado"));
  }

  public Doctor actualizar(int id, Doctor d){
    Doctor db = obtener(id);
    db.setNombre_doctor(d.getNombre_doctor());
    db.setDni(d.getDni());
    db.setFechaNacimiento(d.getFechaNacimiento());
    db.setTelefono(d.getTelefono());
    db.setEmail(d.getEmail());
    db.setActivo(d.getActivo());
    return repo.save(db);
  }

  public void eliminar(int id){
    if(!repo.existsById(id)) throw new NotFoundException("Doctor no encontrado");
    repo.deleteById(id);
  }
}
