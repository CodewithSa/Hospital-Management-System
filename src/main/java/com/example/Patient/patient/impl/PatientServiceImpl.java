package com.example.Patient.patient.impl;

import com.example.Patient.patient.Patient;
import com.example.Patient.patient.PatientRepo;
import com.example.Patient.patient.PatientService;
import com.example.Patient.patient.dto.AddPatientDto;
import com.example.Patient.patient.dto.PatientDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.repository.query.ValueExpressionQueryRewriter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepo patientRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<PatientDto> getAllPatients() {
        List<Patient> patients = patientRepo.findAll();
        return patients.stream()
                .map(patient -> modelMapper
                        .map(patient, PatientDto.class))
                .toList();
    }

    @Override
    public PatientDto getById(Long id) {
        Patient patient = patientRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No Patient found with id: " + id));
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientDto createPatient(AddPatientDto addPatientDto) {
        Patient patient = modelMapper.map(addPatientDto, Patient.class);
        Patient newPatient = patientRepo.save(patient);
        return modelMapper.map(newPatient, PatientDto.class);
    }

    @Override
    public void deleteById(Long id) {
        Patient patient = patientRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + id));
        patientRepo.deleteById(id);
    }

    @Override
    public PatientDto updatePatient(AddPatientDto addPatientDto, Long id) {
        Patient patient = patientRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + id));

        modelMapper.map(addPatientDto, patient);
        patient = patientRepo.save(patient);
        return modelMapper.map(patient, PatientDto.class);
    }

    @Override
    public PatientDto updatePartialFields(Map<String, Object> updateFields, Long id) {
        Patient patient = patientRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + id));

        updateFields.forEach((field, value) -> {
            switch (field) {
                case "name":
                    patient.setName((String) value);
                    break;
                case "contact":
                    patient.setContact((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field not supported!");
            }
        });

        Patient updatedPatient = patientRepo.save(patient);
        return modelMapper.map(updatedPatient, PatientDto.class);
    }


}
