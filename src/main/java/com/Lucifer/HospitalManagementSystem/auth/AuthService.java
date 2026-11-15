package com.Lucifer.HospitalManagementSystem.auth;

import com.Lucifer.HospitalManagementSystem.Security.JwtService;
import com.Lucifer.HospitalManagementSystem.Security.LoginReq;
import com.Lucifer.HospitalManagementSystem.Security.LoginRes;
import com.Lucifer.HospitalManagementSystem.exception.InvalidTokenException;
import com.Lucifer.HospitalManagementSystem.model.Users;
import com.Lucifer.HospitalManagementSystem.repo.UsersRepo;
import com.Lucifer.HospitalManagementSystem.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;


@Service
public class AuthService {
    @Autowired
    private UsersRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager auth;

    @Autowired
    private EmailService emailService;

    //login
    public LoginRes login(LoginReq login) {
        Authentication authentication=auth
                .authenticate(new UsernamePasswordAuthenticationToken(login.email(), login.password()));
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails.getUsername());
        return new LoginRes(token);
    }

    //sending otp
    public String sendOtp(String email){
        Users user = userRepo.findByEmail(email);
        if(user==null){
            throw new InvalidTokenException("Invalid email ");
        }
        String otp= String.format("%06d",new SecureRandom().nextInt(1_000_000));

        user.setResetOtp(passwordEncoder.encode(otp));
        user.setResetOtpExpiredAt(System.currentTimeMillis()+(1000*60*5));
        userRepo.save(user);
        emailService.sendOtpEmail(email,otp);
        return "otp sent successfully";
    }

    //generate Token
    private String generateToken(){

        SecureRandom secureRandom = new SecureRandom();
        byte[] tokenBytes = new byte[32];
        secureRandom.nextBytes(tokenBytes);
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(tokenBytes);
    }

    //verifyOtp
    public String verifyOtp(OtpReq otpReq){
        Users user = userRepo.findByEmail(otpReq.email());
        if(user==null){
            throw new InvalidTokenException("invalid otp");
        }
        if(user.getResetOtp()==null){
            throw  new InvalidTokenException("Otp not Generated");
        }
        if(user.getResetOtpExpiredAt()==null || user.getResetOtpExpiredAt()<System.currentTimeMillis()){
            throw  new InvalidTokenException("Otp expired");
        }
        if(!passwordEncoder.matches(otpReq.otp(), user.getResetOtp())){
            throw  new InvalidTokenException("invalid otp");
        }
        //if otp is correct then genrate reset password token
        String token = generateToken();

        user.setResetToken(passwordEncoder.encode(token));
        user.setResetTokenExpiredAt(System.currentTimeMillis()+(1000*60*6));

        //after generating token the value of reset otp and its expiration will convert into null
        user.setResetOtp(null);
        user.setResetOtpExpiredAt(null);
        userRepo.save(user);
        return token;
    }

    //reset the password
    public String resetPassword(RestTokenReq request){
        Users user=userRepo.findByEmail(request.email());
        if(user==null){
            throw  new InvalidTokenException("Invalid request");
        }
        if (user.getResetToken() == null) {
            throw new InvalidTokenException("Invalid reset token");
        }
        if(user.getResetTokenExpiredAt()==null || user.getResetTokenExpiredAt()<System.currentTimeMillis()){
            throw  new InvalidTokenException("Reset token expired");
        }
        if (!passwordEncoder.matches(request.token(), user.getResetToken())) {
            throw new InvalidTokenException("Invalid reset token");
        }
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setResetToken(null);
        user.setResetTokenExpiredAt(null);
        userRepo.save(user);
        return "password reset successfully";
    }
}
