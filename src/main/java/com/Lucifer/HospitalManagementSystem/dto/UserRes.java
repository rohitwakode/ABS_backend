package com.Lucifer.HospitalManagementSystem.dto;

import com.Lucifer.HospitalManagementSystem.enums.Gender;

import java.time.LocalDateTime;

public record UserRes(

        Integer id,

        String name,

        String email,

        String image,

        String phone,

        Gender gender,

        LocalDateTime dateOfBirth
) {
}
