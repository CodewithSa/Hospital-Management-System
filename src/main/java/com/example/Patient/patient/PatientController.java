package com.example.Patient.patient;

import com.example.Patient.patient.dto.AddPatientDto;
import com.example.Patient.patient.dto.PatientDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<List<PatientDto>> getAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            PatientDto patientDto = patientService.getById(id);
            return ResponseEntity.ok(patientDto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<String> createPatient(@RequestBody AddPatientDto addPatientDto) {
        try {
            patientService.createPatient(addPatientDto);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Patient has successfully created!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Patient hasn't created because of " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delById(@PathVariable Long id) {
        try {
            patientService.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Patient has deleted successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Patient hasn't deleted because of: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updatePatient(@RequestBody AddPatientDto addPatientDto, @PathVariable Long id) {
        try {
            patientService.updatePatient(addPatientDto, id);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Patient has successfully updated!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Patient hasn't updated because of: " + e.getMessage());
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> updatePatientFields(@RequestBody Map<String, Object> update, @PathVariable Long id) {
        try {
            patientService.updatePartialFields(update, id);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Patient has successfully updated!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Patient hasn't updated because of: " + e.getMessage());
        }
    }



}
