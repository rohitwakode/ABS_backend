package com.Lucifer.HospitalManagementSystem.controller;

import com.Lucifer.HospitalManagementSystem.dto.AppointmentRes;
import com.Lucifer.HospitalManagementSystem.dto.DoctorReq;
import com.Lucifer.HospitalManagementSystem.dto.DoctorRes;
import com.Lucifer.HospitalManagementSystem.dto.PatientRes;
import com.Lucifer.HospitalManagementSystem.model.Users;
import com.Lucifer.HospitalManagementSystem.service.AppointmentService;
import com.Lucifer.HospitalManagementSystem.service.DoctorService;
import com.Lucifer.HospitalManagementSystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

     //Create Doctor
    @PostMapping("/doctor")
    public ResponseEntity<DoctorRes> save(@ModelAttribute DoctorReq doctorReq) {
       return new ResponseEntity<>(doctorService.save(doctorReq), HttpStatus.CREATED);
    }

    // Get All Doctors (Admin)
    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorRes>> getAllDoctors() {
        List<DoctorRes> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctors);
    }

    // Get All Patients (Admin only)
    @GetMapping("/patient")
    public ResponseEntity<List<PatientRes>> search() {
        List<PatientRes> patients = patientService.search();
        return ResponseEntity.ok(patients);
    }

    // Delete Appointment (Admin)
    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<String> deleteAppointment(
            @PathVariable Integer appointmentId) {
        appointmentService.deleteAppointment(appointmentId);
        return ResponseEntity.ok("Appointment deleted successfully");
    }

    // Get All Appointments (Admin)
    @GetMapping("/appointment")
    public ResponseEntity<List<AppointmentRes>> findAllAppointments() {
        List<AppointmentRes> appointments =
                appointmentService.findAllAppointments();
        return ResponseEntity.ok(appointments);
    }

    //DeletePatient
    @DeleteMapping("/patient/{id}")
    public ResponseEntity<Void>deletePatientById(@PathVariable Integer id) {
        patientService.deletePatientById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Delete Doctor
    @DeleteMapping("/delete/{docId}")
    public ResponseEntity<String> deleteDoctor(@PathVariable int docId) {
        doctorService.deleteDoctor(docId);
        return ResponseEntity.ok("Doctor deleted successfully");
    }

}
