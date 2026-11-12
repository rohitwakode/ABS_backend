package com.Lucifer.HospitalManagementSystem.model;

import com.Lucifer.HospitalManagementSystem.enums.Gender;
import com.Lucifer.HospitalManagementSystem.enums.Roles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String email;

    private String image;

    private String phone;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private Roles role;

    private LocalDateTime dateOfBirth;

    private String password;



    //reset otpp
    private String resetOtp;
    private Long resetOtpExpiredAt;

    //token for reset password
    private String resetToken;
    private Long resetTokenExpiredAt;

    
}
