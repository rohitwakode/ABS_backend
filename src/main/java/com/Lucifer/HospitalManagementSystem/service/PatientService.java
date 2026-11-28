package com.Lucifer.HospitalManagementSystem.service;

import com.Lucifer.HospitalManagementSystem.dto.AddDto;
import com.Lucifer.HospitalManagementSystem.dto.PatientReq;
import com.Lucifer.HospitalManagementSystem.dto.PatientRes;
import com.Lucifer.HospitalManagementSystem.enums.Roles;
import com.Lucifer.HospitalManagementSystem.exception.EmailConflict;
import com.Lucifer.HospitalManagementSystem.exception.ResourceNotFound;
import com.Lucifer.HospitalManagementSystem.model.Address;
import com.Lucifer.HospitalManagementSystem.model.Patient;
import com.Lucifer.HospitalManagementSystem.model.Users;
import com.Lucifer.HospitalManagementSystem.repo.AddressRepo;
import com.Lucifer.HospitalManagementSystem.repo.PatientRepo;
import com.Lucifer.HospitalManagementSystem.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepo patientRepo;

    @Autowired
    private AddressRepo addressRepo;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Transactional
    public PatientRes save(PatientReq patientReq){
        Patient patient = patientRepo.findByUserEmail(patientReq.user().email());
        if(patient!=null){
            throw new EmailConflict("Patient already exists");
        }
        Users users = new  Users();
        users.setName(patientReq.user().name());
        users.setEmail(patientReq.user().email());
        users.setPhone(patientReq.user().phone());
        users.setGender(patientReq.user().gender());
        users.setRole(Roles.PATIENT);
        users.setDateOfBirth(patientReq.user().dateOfBirth());
        users.setPassword(passwordEncoder.encode(patientReq.user().password()));
        Users savedUser = usersRepo.save(users);
//        emailService.sendToPatient(savedUser.getEmail(),savedUser.getName());
//        smtp not works on render
        Address address = new  Address();
        address.setAddress(patientReq.addReq().address());
        address.setCity(patientReq.addReq().city());
        address.setState(patientReq.addReq().state());
        address.setPincode(patientReq.addReq().pincode());
        address.setCountry(patientReq.addReq().country());
        address.setLatitude(patientReq.addReq().latitude());
        address.setLongitude(patientReq.addReq().longitude());
        Address savedAddress = addressRepo.save(address);

        Patient newPatient = new Patient();
        newPatient.setAddress(savedAddress);
        newPatient.setUser(savedUser);
        newPatient.setImage("https://cdn-icons-png.flaticon.com/512/149/149071.png");
        Patient savedPatient = patientRepo.save(newPatient);

        return mapToRes(savedPatient);
    }

    //update
    Patient getPatientById(int id){
        return patientRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Patient not found"));
    }

    @CachePut(value = "patientProfile", key = "#auth.name")
    @Transactional
    public PatientRes update(Authentication auth, PatientReq patientReq){
        int patientId=patientRepo.findByUserEmail(auth.getName()).getId();
        Patient existingPatient = getPatientById(patientId);

        Users user=existingPatient.getUser();
        if(patientReq.user().name()!= null && !patientReq.user().name().trim().isEmpty()){
            user.setName(patientReq.user().name());
        }
        if(patientReq.user().email()!= null && !patientReq.user().email().trim().isEmpty()){
            user.setEmail(patientReq.user().email());
        }

        if(patientReq.user().phone()!= null && !patientReq.user().phone().trim().isEmpty()){
            user.setPhone(patientReq.user().phone());
        }
        if (patientReq.user().gender()!=null){
            user.setGender(patientReq.user().gender());
        }
        if (patientReq.user().dateOfBirth()!=null){
            user.setDateOfBirth(patientReq.user().dateOfBirth());
        }
        Users savedUser = usersRepo.save(user);

        Address address = existingPatient.getAddress();
        if(patientReq.addReq().address()!=null && !patientReq.addReq().address().trim().isEmpty()){
            address.setAddress(patientReq.addReq().address());
        }
        if(patientReq.addReq().city()!=null && !patientReq.addReq().city().trim().isEmpty()){
            address.setCity(patientReq.addReq().city());
        }
        if(patientReq.addReq().state()!=null && !patientReq.addReq().state().trim().isEmpty()){
            address.setState(patientReq.addReq().state());
        }
        if(patientReq.addReq().pincode()!=null && !patientReq.addReq().pincode().trim().isEmpty()){
            address.setPincode(patientReq.addReq().pincode());
        }
        if(patientReq.addReq().country()!=null && !patientReq.addReq().country().trim().isEmpty()){
            address.setCountry(patientReq.addReq().country());
        }
        if (patientReq.addReq().latitude()!=null){
            address.setLatitude(patientReq.addReq().latitude());
        }
        if (patientReq.addReq().longitude()!=null){
            address.setLongitude(patientReq.addReq().longitude());
        }
        Address savedAddress = addressRepo.save(address);

        existingPatient.setAddress(savedAddress);
        existingPatient.setUser(savedUser);
        Patient savedPatient = patientRepo.save(existingPatient);
        return mapToRes(savedPatient);
    }

    @CacheEvict(value = "patientProfile", key = "#auth.name")
    public void delete(Authentication auth){
        int patientId=patientRepo.findByUserEmail(auth.getName()).getId();
        getPatientById(patientId);
        patientRepo.deleteById(patientId);
    }

    //for admin only
    public List<PatientRes> search(){
        return patientRepo.findAll()
                .stream()
                .map(this::mapToRes)
                .toList();
    }
    //for Admin
    public void deletePatientById(Integer id){
        getPatientById(id);
        patientRepo.deleteById(id);
    }

    //for my profile
    @Cacheable(value = "patientProfile", key = "#auth.name")
    public PatientRes findById(Authentication auth){
        int patientId=patientRepo.findByUserEmail(auth.getName()).getId();
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new ResourceNotFound("Patient not found"));
        return mapToRes(patient);
    }

    PatientRes mapToRes(Patient patient){
        return new PatientRes(
                patient.getId(),
                patient.getUser().getName(),
                patient.getImage() ,
                patient.getUser().getEmail(),
                patient.getUser().getGender(),
                patient.getUser().getPhone(),
                patient.getUser().getDateOfBirth(),
                new AddDto(
                        patient.getAddress().getAddress(),
                        patient.getAddress().getCity(),
                        patient.getAddress().getState(),
                        patient.getAddress().getPincode(),
                        patient.getAddress().getCountry(),
                        patient.getAddress().getLatitude(),
                        patient.getAddress().getLongitude()
                )
        );
    }


}
