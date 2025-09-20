package com.example.Patient.patient.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddPatientDto {
    private String name;
    private String contact;
    private LocalDate createdAt;
}
