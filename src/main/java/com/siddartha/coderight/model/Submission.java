package com.siddartha.coderight.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20000)
    private String code;

    private String language;

    private String status;

    private Long executionTime;

    private Long memoryUsed;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "problem_id")
    private Problem problem;
}