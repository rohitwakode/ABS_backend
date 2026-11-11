package com.Lucifer.HospitalManagementSystem.dto;

public record AddDto(
        String address,

        String city,

        String state,

        String pincode,

        String country,

        Double latitude,

        Double longitude
) {
}
