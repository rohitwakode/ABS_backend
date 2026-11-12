package com.Lucifer.HospitalManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    //for patients

    public void sendEmail(String email, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Welcome to Asclepius – Your Healthcare Journey Starts Here!");

        message.setText(
                "Dear " + name + ",\n\n" +
                        "Welcome to Asclepius!\n\n" +
                        "Thank you for registering with Asclepius Appointment Booking. " +
                        "We are delighted to have you as a part of our healthcare community.\n\n" +
                        "With Asclepius, you can easily book appointments, " +
                        "connect with trusted doctors, and manage your healthcare needs " +
                        "conveniently from one place.\n\n" +
                        "Your health and well-being are our priority.\n\n" +
                        "We look forward to serving you!\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius\n" +
                        "Your Health, Our Priority."
        );

        message.setFrom(email);
        mailSender.send(message);
    }


    public void sendEmailToDoctors(String email, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Welcome to Asclepius – Join Us in Transforming Healthcare!");

        message.setText(
                "Dear " + name + ",\n\n" +
                        "Welcome to Asclepius!\n\n" +
                        "We are pleased to welcome you to the Asclepius Appointment Booking " +
                        "Platform as a valued healthcare professional.\n\n" +
                        "Asclepius is designed to help you manage appointments, " +
                        "connect with patients, and streamline your daily practice.\n\n" +
                        "You can now log in to your account to review appointment requests, " +
                        "accept or manage bookings, and provide the best possible care " +
                        "to your patients.\n\n" +
                        "Thank you for joining us in making healthcare more accessible " +
                        "and convenient.\n\n" +
                        "Wishing you a successful journey with Asclepius!\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius\n" +
                        "Your Health, Our Priority."
        );

        message.setFrom(email);
        mailSender.send(message);
    }


    public void sendOtpMail(String email, String otp) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(email);
        mailMessage.setSubject("Asclepius – OTP Verification");

        mailMessage.setText(
                "Dear User,\n\n" +
                        "We received a request to verify your email address " +
                        "for your Asclepius account.\n\n" +
                        "Your One-Time Password (OTP) is:\n\n" +
                        "        " + otp + "\n\n" +
                        "Please use this OTP to complete your verification process.\n\n" +
                        "Important Security Information:\n" +
                        "- This OTP is valid for 5 minutes only.\n" +
                        "- Do not share this OTP with anyone.\n" +
                        "- The Asclepius team will never ask you to share your OTP.\n\n" +
                        "If you did not request this verification, please ignore this email.\n\n" +
                        "Thank you for choosing Asclepius!\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius\n" +
                        "Your Health, Our Priority."
        );

        mailSender.send(mailMessage);
    }



}
