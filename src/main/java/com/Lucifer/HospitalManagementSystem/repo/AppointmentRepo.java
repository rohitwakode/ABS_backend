package com.Lucifer.HospitalManagementSystem.repo;

import com.Lucifer.HospitalManagementSystem.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment, Integer> {

    List<Appointment> findByDocData_Id(Integer doctorId);
    List<Appointment> findByPatientId(Integer appointmentId);
}