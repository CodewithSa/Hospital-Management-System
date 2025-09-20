package com.example.Patient.patient;

import com.example.Patient.patient.dto.AddPatientDto;
import com.example.Patient.patient.dto.PatientDto;
import org.apache.catalina.filters.AddDefaultCharsetFilter;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface PatientService {
    List<PatientDto> getAllPatients();
    PatientDto getById(Long id);
    PatientDto createPatient(AddPatientDto addPatientDto);
    void deleteById(Long id);
    PatientDto updatePatient(AddPatientDto addPatientDto, Long id);
    PatientDto updatePartialFields(Map<String, Object> updateFields, Long id);
}
