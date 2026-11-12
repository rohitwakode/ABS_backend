package com.Lucifer.HospitalManagementSystem.service;

import com.Lucifer.HospitalManagementSystem.dto.*;
import com.Lucifer.HospitalManagementSystem.exception.IllegalWorkException;
import com.Lucifer.HospitalManagementSystem.exception.ResourceNotFound;
import com.Lucifer.HospitalManagementSystem.model.Appointment;
import com.Lucifer.HospitalManagementSystem.model.Doctor;
import com.Lucifer.HospitalManagementSystem.model.Patient;
import com.Lucifer.HospitalManagementSystem.model.Prescription;
import com.Lucifer.HospitalManagementSystem.repo.AppointmentRepo;
import com.Lucifer.HospitalManagementSystem.repo.DoctorRepo;
import com.Lucifer.HospitalManagementSystem.repo.PatientRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepo appRepo;

    @Autowired
    private PatientRepo patientRepo;

    @Autowired
    private DoctorRepo docRepo;


    @Transactional
    public AppointmentRes saveAppointment(Authentication auth,AppointmentReq appointmentReq){
        int patientId=patientRepo.findByUserEmail(auth.getName()).getId();

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(()->new ResourceNotFound("Patient not found"));

        Doctor doctor= docRepo.findById(appointmentReq.docId())
                .orElseThrow(()->new ResourceNotFound("Doctor not found"));

        if (!doctor.isAvailable()){
            throw new ResourceNotFound("doctor is not available");
        }
        for (Appointment appointment :doctor.getAppointment()) {
            if (appointment.getSlotTime().equals(appointmentReq.slotTime())
                    && appointment.getSlotDate().equals(appointmentReq.slotDate())
                    && !Boolean.TRUE.equals(appointment.getCancelled())) {

                throw new ResourceNotFound("This time slot is already booked");
            }
        }
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDocData(doctor);
        appointment.setSlotTime(appointmentReq.slotTime());
        appointment.setSlotDate(appointmentReq.slotDate());
        appointment.setCreatedAt(LocalDateTime.now());
        appointment.setCancelled(Boolean.FALSE);
        appointment.setFees(doctor.getFees());
        appointment.setPayment(false);
        appointment.setIsCompleted(false);
        Appointment savedAppointment = appRepo.save(appointment);
        return mapToRes(savedAppointment);
    }

    @Transactional
    public AppointmentRes cancelAppointment(Integer appointmentId,Authentication auth){
        int patientId=patientRepo.findByUserEmail(auth.getName()).getId();
        Appointment appointment= appRepo.findById(appointmentId)
                .orElseThrow(()->new ResourceNotFound("appointment not found"));
        if (appointment.getPatient().getId()!=patientId){
            throw new ResourceNotFound("you can't cancel this appointment");
        }
        appointment.setCancelled(Boolean.TRUE);
        Appointment savedAppointment = appRepo.save(appointment);
        return mapToRes(savedAppointment);
    }


    @Transactional
    public AppointmentRes completeAppointment(PrescriptionDTO prescriptionDTO, Integer appointmentId, Authentication auth){
        int doctorId=docRepo.findByUserEmail(auth.getName()).getId();

        Appointment appointment= appRepo.findById(appointmentId)
                .orElseThrow(()->new ResourceNotFound("appointment not found"));
        if (appointment.getDocData().getId()!= doctorId){
            throw new ResourceNotFound("you can't complete this appointment");
        }

        // Prevent multiple completions
        if (Boolean.TRUE.equals(appointment.getIsCompleted())) {
            throw new IllegalWorkException("Appointment is already completed");
        }

        // Prevent completing cancelled appointments
        if (Boolean.TRUE.equals(appointment.getCancelled())) {
            throw new IllegalWorkException("Cancelled appointment cannot be completed");
        }

        Prescription prescription= new Prescription();
        prescription.setDiagnosis(prescriptionDTO.diagnosis());
        prescription.setSymptoms(prescriptionDTO.symptoms());
        prescription.setClinicalNotes(prescriptionDTO.clinicalNotes());
        prescription.setBloodPressure(prescriptionDTO.bloodPressure());
        prescription.setTemperature(prescriptionDTO.temperature());
        prescription.setMedicine(prescriptionDTO.medicine());
        prescription.setAdvice(prescriptionDTO.advice());

        appointment.setIsCompleted(Boolean.TRUE);
        appointment.setPrescription(prescription);

        Appointment savedAppointment = appRepo.save(appointment);
        return mapToRes(savedAppointment);
    }

    //this is for admin
    public void deleteAppointment(Integer appointmentId){
        appRepo.findById(appointmentId)
                .orElseThrow(()->new ResourceNotFound("appointment not found"));
        appRepo.deleteById(appointmentId);
    }

    //this for Admin
    public List<AppointmentRes>findAllAppointments(){
        return appRepo.findAll()
                .stream()
                .map(this::mapToRes)
                .toList();
    }

    public List<AppointmentRes> findByDoctorId(Authentication auth){
        int doctorId=docRepo.findByUserEmail(auth.getName()).getId();
        return appRepo.findByDocData_Id(doctorId)
                .stream()
                .map(this::mapToRes)
                .toList();
    }

    public List<AppointmentRes> findByPatientId(Authentication auth){
        int patientId=patientRepo.findByUserEmail(auth.getName()).getId();
        return appRepo.findByPatientId(patientId)
                .stream()
                .map(this::mapToRes)
                .toList();
    }

    AppointmentRes mapToRes(Appointment appointment){
        return new AppointmentRes(
                appointment.getId(),
                appointment.getSlotTime(),
                appointment.getSlotDate(),
                new PatientRes(
                        appointment.getPatient().getId(),
                        appointment.getPatient().getUser().getName(),
                        appointment.getPatient().getUser().getImage(),
                        appointment.getPatient().getUser().getEmail(),
                        appointment.getPatient().getUser().getGender(),
                        appointment.getPatient().getUser().getPhone(),
                        appointment.getPatient().getUser().getDateOfBirth(),
                        new AddDto(
                                appointment.getPatient().getAddress().getAddress(),
                                appointment.getPatient().getAddress().getCity(),
                                appointment.getPatient().getAddress().getState(),
                                appointment.getPatient().getAddress().getPincode(),
                                appointment.getPatient().getAddress().getCountry(),
                                appointment.getPatient().getAddress().getLatitude(),
                                appointment.getPatient().getAddress().getLongitude()
                        )
                        ),
                new DoctorRes(
                        appointment.getDocData().getId(),
                        appointment.getDocData().getUser().getName(),
                        appointment.getDocData().getUser().getImage(),
                        appointment.getDocData().getUser().getEmail(),
                        appointment.getDocData().getSpeciality(),
                        appointment.getDocData().getDegree(),
                        appointment.getDocData().getExperience(),
                        appointment.getDocData().getAbout(),
                        appointment.getDocData().isAvailable(),
                        appointment.getDocData().getFees(),
                        new AddDto(
                                appointment.getDocData().getAddress().getAddress(),
                                appointment.getDocData().getAddress().getCity(),
                                appointment.getDocData().getAddress().getState(),
                                appointment.getDocData().getAddress().getPincode(),
                                appointment.getDocData().getAddress().getCountry(),
                                appointment.getDocData().getAddress().getLatitude(),
                                appointment.getDocData().getAddress().getLongitude()

                        )
                ),
                appointment.getFees(),
                appointment.getCreatedAt(),
                appointment.getCancelled(),
                appointment.getPayment(),
                appointment.getIsCompleted(),
               mapToPrescription(appointment)
        );

    }

    private PrescriptionDTO mapToPrescription(Appointment appointment) {
        if (appointment.getPrescription() == null) {
            return null;
        }
        return new PrescriptionDTO(
                appointment.getPrescription().getDiagnosis(),
                appointment.getPrescription().getSymptoms(),
                appointment.getPrescription().getClinicalNotes(),
                appointment.getPrescription().getBloodPressure(),
                appointment.getPrescription().getTemperature(),
                appointment.getPrescription().getMedicine(),
                appointment.getPrescription().getAdvice()
        );
    }



}
