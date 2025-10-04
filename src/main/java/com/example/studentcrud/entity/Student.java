
package com.example.studentcrud.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.*;

@Entity
@Table(name = "students")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be <= 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Major is required")
    @Size(max = 100, message = "Major must be <= 100 characters")
    @Column(nullable = false, length = 100)
    private String major;

    @NotNull(message = "Grade is required")
    @DecimalMin(value = "0.0", message = "Grade must be >= 0")
    @DecimalMax(value = "100.0", message = "Grade must be <= 100")
    @Column(nullable = false)
    private Double grade;
}
