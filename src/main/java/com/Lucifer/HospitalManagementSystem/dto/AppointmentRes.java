package com.Lucifer.HospitalManagementSystem.dto;

import com.Lucifer.HospitalManagementSystem.model.Doctor;
import com.Lucifer.HospitalManagementSystem.model.Patient;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record AppointmentRes(

        int id,

        LocalTime slotTime,

        LocalDate slotDate,

        PatientRes patient,

        DoctorRes docData,

        BigDecimal fees,

        LocalDateTime createdAt,

        Boolean cancelled,

        Boolean payment,

        Boolean isCompleted,

        PrescriptionDTO prescription

) {
}
