package com.Lucifer.HospitalManagementSystem.repo;

import com.Lucifer.HospitalManagementSystem.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address, Integer> {
}