package com.Lucifer.HospitalManagementSystem.dto;

import com.Lucifer.HospitalManagementSystem.enums.Gender;

import java.time.LocalDateTime;

public record UserReq(

        String name,

        String email,

        String image,

        String phone,

        Gender gender,

        LocalDateTime dateOfBirth,

        String password

) {
}
