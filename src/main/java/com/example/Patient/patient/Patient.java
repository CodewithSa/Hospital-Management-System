package com.example.Patient.patient;

import com.example.Patient.patient.type.BloodGroup;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;
import org.bouncycastle.pqc.legacy.math.linearalgebra.IntegerFunctions;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotNull(message = "Enter the patient name")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "Enter the contact number")
    private String contact;
    private byte age;
    private BloodGroup bloodGroup;

    @CreatedDate
    private LocalDate createdAt;
}
