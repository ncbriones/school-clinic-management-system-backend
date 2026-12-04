package com.scms.api.dto.response;

import java.time.LocalDate;

public record CreatePatientResponse(
        Long id,
        String patientContactNumber,
        String firstName,
        String lastName,
        String gender,
        LocalDate dateOfBirth,
        String emergencyContactNumber
) {
}
