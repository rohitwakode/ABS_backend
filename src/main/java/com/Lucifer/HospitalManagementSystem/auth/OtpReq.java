package com.Lucifer.HospitalManagementSystem.auth;

public record OtpReq(
        String email,
        String otp
) {
}
