package com.Lucifer.HospitalManagementSystem.repo;

import com.Lucifer.HospitalManagementSystem.model.Doctor;
import com.Lucifer.HospitalManagementSystem.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends JpaRepository<Users, Integer> {
    Users findByEmail(String email);

}