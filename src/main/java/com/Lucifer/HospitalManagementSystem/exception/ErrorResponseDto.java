package com.Lucifer.HospitalManagementSystem.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

public record ErrorResponseDto(
        LocalDateTime timeStamp,
        int Status,
        String error,
        Object message,
        String path
        ) {
}
