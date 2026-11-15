package com.Lucifer.HospitalManagementSystem.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String image = "https://cdn-icons-png.flaticon.com/512/149/149071.png";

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
    private Address address;

    @OneToMany(
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
    mappedBy = "patient")
    private List<Appointment> appointments=new ArrayList<>();
}
