package com.Lucifer.HospitalManagementSystem.model;

import com.Lucifer.HospitalManagementSystem.dto.UserReq;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String speciality;

    private String degree;

    private String experience;

    private String about;

    private boolean available;

    private BigDecimal fees;

    private LocalDateTime regDate;

    private String image;

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JoinColumn(name = "user_id", unique = true)
    private Users user;

    @OneToOne(
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JoinColumn
    private Address address;


    @OneToMany(
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL,
            mappedBy = "docData"
    )
    private List<Appointment> appointment= new ArrayList<>();

}
