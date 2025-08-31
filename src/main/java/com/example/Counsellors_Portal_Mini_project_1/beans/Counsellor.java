package com.example.Counsellors_Portal_Mini_project_1.beans;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Table(name = "counsellor")
@Setter
@Getter
public class Counsellor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer counsellorId;
    private String counsellorName;
    private String email;
    private String password;
    private Long phoneNumber;
    @CreationTimestamp
    private LocalDate createdAt;


}
