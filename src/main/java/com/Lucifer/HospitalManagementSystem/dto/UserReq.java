package com.Lucifer.HospitalManagementSystem.dto;

import com.Lucifer.HospitalManagementSystem.enums.Gender;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

public record UserReq(

        String name,

        String email,

        String phone,

        Gender gender,

        LocalDateTime dateOfBirth,

        String password

) {
}
