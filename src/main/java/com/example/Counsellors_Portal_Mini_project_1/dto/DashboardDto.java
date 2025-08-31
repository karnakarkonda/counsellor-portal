package com.example.Counsellors_Portal_Mini_project_1.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardDto {

    private int totalEnquiries;
    private int openEnquiries;
    private int enrolledEnquiries;
    private int lostEnquiries;
}
