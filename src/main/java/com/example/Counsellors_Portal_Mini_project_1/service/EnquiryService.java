package com.example.Counsellors_Portal_Mini_project_1.service;


import com.example.Counsellors_Portal_Mini_project_1.dto.EnquiryDto;
import com.example.Counsellors_Portal_Mini_project_1.dto.DashboardDto;

import java.util.List;

public interface EnquiryService {

    public DashboardDto getDashBoardInfo(Integer counsellorId);

    public boolean upsertEnquiry(EnquiryDto enquiryDto, Integer counsellorId);

    public List<EnquiryDto> viewEnquiry(Integer counsellorId);

    public List<EnquiryDto> filterEnquiry(EnquiryDto enquiryDto, Integer counsellorId);

    public EnquiryDto getEnquiry(Integer enqId);
}
