package com.example.Counsellors_Portal_Mini_project_1.dto;

import lombok.Data;

@Data
public class EnquiryDto {
    private Integer enquiryId;
    private String name;
    private Long phoneNumber;
    private String classMode;
    private String course;
    private String status;

}
