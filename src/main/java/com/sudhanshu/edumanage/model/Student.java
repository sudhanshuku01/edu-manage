package com.sudhanshu.edumanage.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "students", indexes = {
        @Index(columnList = "email"), @Index(columnList = "firstName,lastName")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private String course; // e.g., CSE, ECE
    private Integer year; // year of study

    private LocalDateTime createdAt = LocalDateTime.now();
}
