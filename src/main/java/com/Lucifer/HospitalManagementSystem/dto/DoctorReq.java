package com.Lucifer.HospitalManagementSystem.dto;

import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

public record DoctorReq(
        UserReq user,

        AddDto addReq,

        String speciality,

        String degree,

        String experience,

        String about,

        boolean available,

        BigDecimal fees,

        MultipartFile image
) {
}
