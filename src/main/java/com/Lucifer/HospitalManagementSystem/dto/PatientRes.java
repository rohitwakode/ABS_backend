package com.Lucifer.HospitalManagementSystem.dto;

import com.Lucifer.HospitalManagementSystem.enums.Gender;

import java.time.LocalDateTime;

public record PatientRes(

        int Id,

        String name,

        String image,

        String email,

        Gender gender,

        String phone,

        LocalDateTime dateOfBirth,

        AddDto addRes
) {
}
