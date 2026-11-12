package com.Lucifer.HospitalManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "prescription")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String diagnosis;

    private String symptoms;

    private String clinicalNotes;

    private String bloodPressure;

    private String temperature;

    private String medicine;

    private String advice;
}
