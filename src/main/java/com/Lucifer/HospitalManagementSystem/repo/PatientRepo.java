package com.Lucifer.HospitalManagementSystem.repo;

import com.Lucifer.HospitalManagementSystem.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Integer> {

    Patient findByUserEmail(String email);
}
