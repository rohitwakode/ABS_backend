package com.Lucifer.HospitalManagementSystem.config;

import com.Lucifer.HospitalManagementSystem.enums.Roles;
import com.Lucifer.HospitalManagementSystem.model.Users;
import com.Lucifer.HospitalManagementSystem.repo.UsersRepo;
import com.Lucifer.HospitalManagementSystem.service.EmailService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AminDataInitializer implements CommandLineRunner {


    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Transactional
    @Override
    public void run(String... args) throws Exception {

        String admin = "rohitwakode456@gmail.com";
        String password = "Madhubala";

        Users user=usersRepo.findByEmail(admin);
        if(user !=null){
            System.out.println("Admin Already Exists");
        }
        else{
            user = new Users();
            user.setName("ADMIN");
            user.setEmail(admin);
            user.setPassword(passwordEncoder.encode(password));
            user.setRole(Roles.ADMIN);
            usersRepo.save(user);

            emailService.sendToPatient(admin, user.getName());
            System.out.println("=============================");
            System.out.println("Admin Created");
            System.out.println("Email : "+admin);
            System.out.println("Password : "+password);
            System.out.println("=============================");

        }


    }


}
