package com.Lucifer.HospitalManagementSystem.auth;

import com.Lucifer.HospitalManagementSystem.Security.LoginReq;
import com.Lucifer.HospitalManagementSystem.Security.LoginRes;
import com.Lucifer.HospitalManagementSystem.dto.PatientReq;
import com.Lucifer.HospitalManagementSystem.dto.PatientRes;
import com.Lucifer.HospitalManagementSystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private PatientService patientService;

    //login
    @PostMapping("/login")
    private ResponseEntity<LoginRes> login(@RequestBody LoginReq loginReq) {
        return new ResponseEntity<>(authService.login(loginReq), HttpStatus.OK);
    }

    // Create Patient
    @PostMapping("/new")
    public ResponseEntity<PatientRes> save(@RequestBody PatientReq patientReq) {
        return new ResponseEntity<>(patientService.save(patientReq), HttpStatus.OK);
    }

    // Send OTP to email
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email) {
        return ResponseEntity.ok(authService.sendOtp(email));
    }

    // Verify OTP
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpReq otpReq) {
        String token = authService.verifyOtp(otpReq);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    // Reset password
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody RestTokenReq passToken) {
        return new ResponseEntity<>(authService.resetPassword(passToken), HttpStatus.OK);
    }
}
