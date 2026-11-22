
package com.Lucifer.HospitalManagementSystem.controller;

import com.Lucifer.HospitalManagementSystem.dto.AppointmentRes;
import com.Lucifer.HospitalManagementSystem.dto.DoctorReq;
import com.Lucifer.HospitalManagementSystem.dto.DoctorRes;
import com.Lucifer.HospitalManagementSystem.dto.PrescriptionDTO;
import com.Lucifer.HospitalManagementSystem.service.AppointmentService;
import com.Lucifer.HospitalManagementSystem.service.DoctorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    // Update Doctor
    @PutMapping
    public ResponseEntity<DoctorRes> updateDoctor(
            Authentication auth,
            @ModelAttribute DoctorReq doctorReq) {
        DoctorRes response = doctorService.updateDoctor(auth, doctorReq);
        return ResponseEntity.ok(response);
    }

    // Get Doctors profile
    @GetMapping("/profile")
    public ResponseEntity<DoctorRes> getById(
            Authentication auth) {
        DoctorRes response = doctorService.getMyProfile(auth);
        return ResponseEntity.ok(response);
    }


    // Get Appointments of Doc
    @GetMapping("/appointment")
    public ResponseEntity<List<AppointmentRes>> findByDoctorId(
            Authentication auth) {
        List<AppointmentRes> appointments =
                appointmentService.findByDoctorId(auth);
        return ResponseEntity.ok(appointments);
    }


     //Complete Appointment (Doctor)
        @PutMapping("/complete/{appointmentId}")
    public ResponseEntity<AppointmentRes> completeAppointment(
            @RequestBody PrescriptionDTO  prescriptionDTO,
            @PathVariable Integer appointmentId,
            Authentication auth) {
        AppointmentRes response =
                appointmentService.completeAppointment(prescriptionDTO, appointmentId, auth);
        return ResponseEntity.ok(response);
    }


}
