package com.example.Counsellors_Portal_Mini_project_1.dto;

import lombok.Data;

@Data
public class CounsellorDto {


    private Integer counsellorId;
    private String counsellorName;
    private String email;
    private String password;
    private Long phoneNumber;

}
