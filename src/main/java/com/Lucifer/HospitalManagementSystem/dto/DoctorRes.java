package com.Lucifer.HospitalManagementSystem.dto;

import java.math.BigDecimal;


public record DoctorRes(

        int docId,

        String docName,

        String docImage,

        String email,

        String speciality,

        String degree,

        String experience,

        String about,

        boolean available,

        BigDecimal fees,

        AddDto address
) {
}
