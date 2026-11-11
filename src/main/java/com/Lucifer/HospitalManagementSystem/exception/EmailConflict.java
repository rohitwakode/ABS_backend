package com.Lucifer.HospitalManagementSystem.exception;

public class EmailConflict extends RuntimeException {
    public EmailConflict(String message) {
        super(message);
    }
}
