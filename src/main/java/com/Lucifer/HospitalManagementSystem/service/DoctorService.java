package com.Lucifer.HospitalManagementSystem.service;
import com.Lucifer.HospitalManagementSystem.dto.AddDto;
import com.Lucifer.HospitalManagementSystem.dto.DoctorReq;
import com.Lucifer.HospitalManagementSystem.dto.DoctorRes;
import com.Lucifer.HospitalManagementSystem.enums.Roles;
import com.Lucifer.HospitalManagementSystem.exception.EmailConflict;
import com.Lucifer.HospitalManagementSystem.exception.ResourceNotFound;
import com.Lucifer.HospitalManagementSystem.model.Address;
import com.Lucifer.HospitalManagementSystem.model.Doctor;
import com.Lucifer.HospitalManagementSystem.model.Users;
import com.Lucifer.HospitalManagementSystem.repo.AddressRepo;
import com.Lucifer.HospitalManagementSystem.repo.DoctorRepo;
import com.Lucifer.HospitalManagementSystem.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private AddressRepo addressRepo;

    @Autowired
    private UsersRepo usersRepo;

    @Autowired
    private DoctorRepo doctorRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private CloudinaryService cloudinaryService;

    //new
    public DoctorRes save(DoctorReq docDto) {
        Doctor doc=doctorRepo.findByUserEmail(docDto.user().email());
        if(doc!=null){
            throw new EmailConflict("Doctor already exists");
        }
        String profileImage= cloudinaryService.uploadFile(docDto.image(), "doctors_images");
        Users users= new  Users();
        users.setName(docDto.user().name());
        users.setEmail(docDto.user().email());
        users.setImage(profileImage);
        users.setPhone(docDto.user().phone());
        users.setGender(docDto.user().gender());
        users.setRole(Roles.DOCTOR);
        users.setDateOfBirth(docDto.user().dateOfBirth());
        users.setPassword(passwordEncoder.encode(docDto.user().password()));
        Users user=usersRepo.save(users);

       // emailService.sendToDoctor(user.getEmail(), user.getName());
        // this is for smtp not work on render

        Address address=new Address();
        address.setAddress(docDto.addReq().address());
        address.setCity(docDto.addReq().city());
        address.setState(docDto.addReq().state());
        address.setPincode(docDto.addReq().pincode());
        address.setCountry(docDto.addReq().country());
        address.setLatitude(docDto.addReq().latitude());
        address.setLongitude(docDto.addReq().longitude());
        Address address1=addressRepo.save(address);

        Doctor doctor= new  Doctor();
        doctor.setUser(user);
        doctor.setAddress(address1);
        doctor.setSpeciality(docDto.speciality());
        doctor.setDegree(docDto.degree());
        doctor.setExperience(docDto.experience());
        doctor.setAbout(docDto.about());
        doctor.setAvailable(docDto.available());
        doctor.setFees(docDto.fees());
        Doctor saved=doctorRepo.save(doctor);
        return mapToRes(saved);
    }

    //update
    Doctor getDocById(int id){
        return doctorRepo.findById(id)
                .orElseThrow(()->new ResourceNotFound("Doctor not found"));
    }
    public DoctorRes updateDoctor(Authentication auth, DoctorReq docDto) {
      int id =doctorRepo.findByUserEmail(auth.getName()).getId();

        Doctor existingDoc=getDocById(id);
        Users users=existingDoc.getUser();
        if(docDto.user().name()!=null && !docDto.user().name().trim().isEmpty()){
            users.setName(docDto.user().name());
        }
        if(docDto.user().email()!=null && !docDto.user().email().trim().isEmpty()){
            users.setEmail(docDto.user().email());
        }

        if (docDto.image() != null && !docDto.image().isEmpty()) {
            String profileImage = cloudinaryService.uploadFile(
                    docDto.image(), "doctors_images"
            );
            users.setImage(profileImage);
        }

        if(docDto.user().phone()!=null && !docDto.user().phone().trim().isEmpty()){
            users.setPhone(docDto.user().phone());
        }
        if (docDto.user().gender()!=null){
            users.setGender(docDto.user().gender());
        }
        if (docDto.user().dateOfBirth()!=null){
            users.setDateOfBirth(docDto.user().dateOfBirth());
        }
        Users updatedUser =usersRepo.save(users);

        Address address= existingDoc.getAddress();
        if(docDto.addReq().address()!=null && !docDto.addReq().address().trim().isEmpty()){
            address.setAddress(docDto.addReq().address());
        }
        if(docDto.addReq().city()!=null && !docDto.addReq().city().trim().isEmpty()){
            address.setCity(docDto.addReq().city());
        }
        if(docDto.addReq().state()!=null && !docDto.addReq().state().trim().isEmpty()){
            address.setState(docDto.addReq().state());
        }
        if(docDto.addReq().pincode()!=null && !docDto.addReq().pincode().trim().isEmpty()){
            address.setPincode(docDto.addReq().pincode());
        }
        if(docDto.addReq().country()!=null && !docDto.addReq().country().trim().isEmpty()){
            address.setCountry(docDto.addReq().country());
        }
        if (docDto.addReq().latitude()!=null){
            address.setLatitude(docDto.addReq().latitude());
        }
        if (docDto.addReq().longitude()!=null){
            address.setLongitude(docDto.addReq().longitude());
        }
        Address updatedAdd= addressRepo.save(address);

        existingDoc.setUser(updatedUser);
        existingDoc.setAddress(updatedAdd);

        if(docDto.speciality()!=null && !docDto.speciality().trim().isEmpty()){
            existingDoc.setSpeciality(docDto.speciality());
        }
        if (docDto.degree()!=null&& !docDto.degree().trim().isEmpty()){
            existingDoc.setDegree(docDto.degree());
        }
        if (docDto.experience()!=null&& !docDto.experience().trim().isEmpty()){
            existingDoc.setExperience(docDto.experience());
        }
        if (docDto.about()!=null&& !docDto.about().trim().isEmpty()){
            existingDoc.setAbout(docDto.about());
        }
        if (docDto.fees()!=null){
            existingDoc.setFees(docDto.fees());
        }
        existingDoc.setAvailable(docDto.available());
        Doctor updated= doctorRepo.save(existingDoc);
        return mapToRes(updated);
    }

    //getMyProfile
    public DoctorRes getMyProfile(Authentication auth) {
        int id=doctorRepo.findByUserEmail(auth.getName()).getId();
        Doctor doc=doctorRepo.findById(id)
                .orElseThrow(()->new ResourceNotFound("Doctor not found"));
        return mapToRes(doc);
    }

    //deleteForAdmin
    public void deleteDoctor(int id){
        getDocById(id);
        doctorRepo.deleteById(id);
    }

    //getByIdForUser
    public DoctorRes getById(int id){
        Doctor doc=doctorRepo.findById(id)
                .orElseThrow(()->new ResourceNotFound("Doctor not found"));
        return mapToRes(doc);
    }

    //getAllForAdmin
    public List<DoctorRes> getAllDoctors(){
        return doctorRepo.findAll()
                .stream()
                .map(this::mapToRes)
                .toList();
    }

    //helper
    DoctorRes mapToRes(Doctor doc){
        return new DoctorRes(
                doc.getId(),
                doc.getUser().getName(),
                doc.getUser().getImage(),
                doc.getUser().getEmail(),
                doc.getSpeciality(),
                doc.getDegree(),
                doc.getExperience(),
                doc.getAbout(),
                doc.isAvailable(),
                doc.getFees(),
                new AddDto(
                        doc.getAddress().getAddress(),
                        doc.getAddress().getCity(),
                        doc.getAddress().getState(),
                        doc.getAddress().getPincode(),
                        doc.getAddress().getCountry(),
                        doc.getAddress().getLatitude(),
                        doc.getAddress().getLongitude())
        );
    }
}











