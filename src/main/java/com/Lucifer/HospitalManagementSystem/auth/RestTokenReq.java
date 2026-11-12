package com.Lucifer.HospitalManagementSystem.auth;

public record RestTokenReq(
        String email,
        String token,
        String password) {
}
