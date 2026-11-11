
package com.Lucifer.HospitalManagementSystem.controller;

import com.Lucifer.HospitalManagementSystem.dto.*;
import com.Lucifer.HospitalManagementSystem.service.AppointmentService;
import com.Lucifer.HospitalManagementSystem.service.DoctorService;
import com.Lucifer.HospitalManagementSystem.service.PatientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;


    // Update Patient
    @PutMapping("/update")
    public ResponseEntity<PatientRes> update(
           Authentication auth,
            @RequestBody PatientReq patientReq) {
        PatientRes response = patientService.update(auth, patientReq);
        return ResponseEntity.ok(response);
    }

    // Delete Patient
    @DeleteMapping("/delete")
    public ResponseEntity<String> delete(Authentication auth) {
        patientService.delete(auth);
       return new ResponseEntity<>("Deleted", HttpStatus.NO_CONTENT);
    }

    // Get  (My Profile)
    @GetMapping("/profile")
    public ResponseEntity<PatientRes> findById(
            Authentication auth) {
        PatientRes response = patientService.findById(auth);
        return ResponseEntity.ok(response);
    }

    // Get Appointments of Patient
    @GetMapping("/myAppointments")
    public ResponseEntity<List<AppointmentRes>> findByPatientId(
            Authentication auth) {
        List<AppointmentRes> appointments =
                appointmentService.findByPatientId(auth);

        return ResponseEntity.ok(appointments);
    }

    // Book Appointment
    @PostMapping("/appointment")
    public ResponseEntity<AppointmentRes> saveAppointment(
            @RequestBody AppointmentReq appointmentReq, Authentication auth) {
        AppointmentRes response =
                appointmentService.saveAppointment( auth,appointmentReq);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Cancel Appointment (Patient)
    @PutMapping("/cancel/{appointmentId}")
    public ResponseEntity<AppointmentRes> cancelAppointment(
            @PathVariable Integer appointmentId,
            Authentication auth) {
        AppointmentRes response =
                appointmentService.cancelAppointment(appointmentId, auth);

        return ResponseEntity.ok(response);
    }

    // Get Doctors profile
    @GetMapping("/doctor/{id}")
    public ResponseEntity<DoctorRes> getById(
            @PathVariable int id) {
        DoctorRes response = doctorService.getById(id);
        return ResponseEntity.ok(response);
    }

    // Get All Doctors (Admin)
    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorRes>> getAllDoctors() {
        List<DoctorRes> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctors);
    }

}
