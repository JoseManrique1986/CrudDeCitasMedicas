package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Model.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
	
}
