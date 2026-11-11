package com.Lucifer.HospitalManagementSystem.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentReq(
        int docId,
        LocalTime slotTime,
        LocalDate slotDate
) {
}
