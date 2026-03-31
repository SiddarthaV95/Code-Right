package com.siddartha.coderight.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 5000)
    private String inputData;

    @Column(length = 5000)
    private String expectedOutput;

    private boolean sample;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "problem_id")
    private Problem problem;
}