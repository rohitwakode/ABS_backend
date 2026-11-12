package com.Lucifer.HospitalManagementSystem.dto;

public record PrescriptionDTO(

        String diagnosis,

        String symptoms,

        String clinicalNotes,

        String bloodPressure,

        String temperature,

        String medicine,

        String advice
) {
}
