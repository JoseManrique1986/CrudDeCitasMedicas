package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
	
}
