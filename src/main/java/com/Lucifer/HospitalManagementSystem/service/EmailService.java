
package com.Lucifer.HospitalManagementSystem.service;



import com.Lucifer.HospitalManagementSystem.exception.InvalidEmail;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;

import java.util.*;

@Service
public class EmailService {

    @Value("${resend.api-key}")
    private String apiKey;

    @Value("${email.from}")
    private String fromEmail;

    private final RestTemplate restTemplate = new RestTemplate();

    // Common email sending method
    private void sendMail(String email, String subject, String text) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new InvalidEmail("Resend API key is missing");
        }

        if (fromEmail == null || fromEmail.isBlank()) {
            throw new InvalidEmail("Email sender is missing");
        }

        String url = "https://api.resend.com/emails";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = new HashMap<>();
        body.put("from", fromEmail);
        body.put("to", Collections.singletonList(email));
        body.put("subject", subject);
        body.put("text", text);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        try {

            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            url,
                            request,
                            String.class
                    );

            // Log successful response
            System.out.println("Email sent successfully!");
            System.out.println("Resend response: " + response.getBody());
            System.out.println("Status: " + response.getStatusCode());

        } catch (HttpStatusCodeException e) {

            System.err.println("Resend HTTP Status: " + e.getStatusCode());
            System.err.println("Resend Error: " + e.getResponseBodyAsString());

            throw new InvalidEmail(
                    "Email sending failed: " + e.getResponseBodyAsString()
            );

        } catch (RestClientException e) {

            e.printStackTrace();

            throw new InvalidEmail(
                    "Email service is currently unavailable."
            );
        }
    }


    // Patient welcome email
    public void sendEmail(String email, String name) {

        String message =
                "Dear " + name + ",\n\n" +
                        "Welcome to Asclepius!\n\n" +
                        "Thank you for registering with Asclepius Appointment Booking.\n\n" +
                        "You can easily book appointments, connect with trusted doctors, " +
                        "and manage your healthcare needs conveniently.\n\n" +
                        "Your health and well-being are our priority.\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius\n" +
                        "Your Health, Our Priority.";

        sendMail(
                email,
                "Welcome to Asclepius – Your Healthcare Journey Starts Here!",
                message
        );
    }

    // Doctor welcome email
    public void sendEmailToDoctors(String email, String name) {

        String message =
                "Dear " + name + ",\n\n" +
                        "Welcome to Asclepius!\n\n" +
                        "We are pleased to welcome you as a valued healthcare professional.\n\n" +
                        "You can manage appointments, connect with patients, " +
                        "and streamline your daily practice.\n\n" +
                        "Thank you for joining us!\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius\n" +
                        "Your Health, Our Priority.";

        sendMail(
                email,
                "Welcome to Asclepius – Join Us in Transforming Healthcare!",
                message
        );
    }

    // OTP email
    public void sendOtpMail(String email, String otp) {

        String message =
                "Dear User,\n\n" +
                        "We received a request to verify your email address " +
                        "for your Asclepius account.\n\n" +
                        "Your One-Time Password (OTP) is:\n\n" +
                        "        " + otp + "\n\n" +
                        "This OTP is valid for 5 minutes only.\n" +
                        "Do not share this OTP with anyone.\n\n" +
                        "If you did not request this verification, ignore this email.\n\n" +
                        "Best Regards,\n" +
                        "Team Asclepius";

        sendMail(
                email,
                "Asclepius – OTP Verification",
                message
        );
    }
}
