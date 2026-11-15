
package com.Lucifer.HospitalManagementSystem.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {


    @Autowired
    private JavaMailSender mailSender;

    //send forget password otp
    public void sendOtpEmail(String email, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Asclepius | OTP Verification");

        message.setText(
                "Dear User,\n\n" +
                        "Welcome to Asclepius Appointment System!\n\n" +
                        "Your One-Time Password (OTP) for verification is: " + otp + "\n\n" +
                        "Please note that this OTP is valid for 5 minutes only. " +
                        "For your security, do not share this OTP with anyone.\n\n" +
                        "If you did not request this verification, please ignore this email.\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius"
        );

        mailSender.send(message);
    }

    //send to patient
    public void sendToPatient(String email, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Welcome to Asclepius | Your Healthcare Journey Starts Here");
        message.setText(
                "Dear " + name + ",\n\n" +
                        "Welcome to Asclepius Appointment System!\n\n" +
                        "We are delighted to have you on board. Your health and well-being " +
                        "are our top priorities.\n\n" +
                        "With Asclepius, you can:\n" +
                        "- Easily discover and connect with qualified doctors.\n" +
                        "- Book medical appointments conveniently.\n" +
                        "- Manage your appointments with ease.\n" +
                        "- Take a step towards better and healthier living.\n\n" +
                        "Your journey towards accessible and hassle-free healthcare starts here!\n\n" +
                        "Thank you for choosing Asclepius.\n\n" +
                        "Stay Healthy, Stay Happy!\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius"
        );
        mailSender.send(message);
    }


    //send to doctor
    public void sendToDoctor(String email, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Welcome to Asclepius | Empowering Healthcare Together");

        message.setText(
                "Dear Dr. " + name + ",\n\n" +
                        "Welcome to Asclepius Appointment System!\n\n" +
                        "We are excited to have you join our healthcare community. " +
                        "Your expertise and dedication play an important role in making " +
                        "quality healthcare accessible to everyone.\n\n" +
                        "With Asclepius, you can:\n" +
                        "- Manage patient appointments efficiently.\n" +
                        "- Connect with patients seamlessly.\n" +
                        "- Organize and manage your consultation schedule.\n" +
                        "- Focus more on what matters most — patient care.\n\n" +
                        "Together, let's make healthcare simpler, smarter, and more accessible.\n\n" +
                        "Thank you for being a part of Asclepius.\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius"
        );

        mailSender.send(message);
    }

}
