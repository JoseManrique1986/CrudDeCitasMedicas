package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Model.Cita;

public interface CitaRepository extends JpaRepository<Cita, Long> {
	
}
