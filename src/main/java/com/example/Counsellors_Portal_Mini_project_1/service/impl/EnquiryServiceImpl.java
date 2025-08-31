package com.example.Counsellors_Portal_Mini_project_1.service.impl;

import com.example.Counsellors_Portal_Mini_project_1.beans.Counsellor;
import com.example.Counsellors_Portal_Mini_project_1.beans.Enquiry;
import com.example.Counsellors_Portal_Mini_project_1.dto.DashboardDto;
import com.example.Counsellors_Portal_Mini_project_1.dto.EnquiryDto;
import com.example.Counsellors_Portal_Mini_project_1.repo.CounsellorRepo;
import com.example.Counsellors_Portal_Mini_project_1.repo.EnquiryRepo;
import com.example.Counsellors_Portal_Mini_project_1.service.EnquiryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnquiryServiceImpl implements EnquiryService {

    @Autowired
    private EnquiryRepo enquiryRepo;

    @Autowired
    private CounsellorRepo counsellorRepo;

    int totalEnquiries;
    int openEnquiries;
    int enrolledEnquiries;
    int lostEnquiries;

    @Override
    public DashboardDto getDashBoardInfo(Integer counsellorId) {
        List<Enquiry> enquiryList = enquiryRepo.findByCounsellorCounsellorId(counsellorId);
        totalEnquiries = enquiryList.size();
        openEnquiries = enquiryList.stream().filter(e -> e.getStatus().equalsIgnoreCase("OPEN")).
                collect(Collectors.toList()).size();
        enrolledEnquiries = enquiryList.stream().filter(e -> e.getStatus().equalsIgnoreCase("ENROLL")).
                collect(Collectors.toList()).size();
        lostEnquiries = enquiryList.stream().filter(e -> e.getStatus().equalsIgnoreCase("LOST")).
                collect(Collectors.toList()).size();
        totalEnquiries = enquiryList.size();
// builder is used to build the object with data. note: add @Builder in dto
        return DashboardDto.builder().
                totalEnquiries(totalEnquiries).
                openEnquiries(openEnquiries).
                enrolledEnquiries(enrolledEnquiries).
                lostEnquiries(lostEnquiries)
                .build();
    }

    @Override
    public boolean upsertEnquiry(EnquiryDto enquiryDto, Integer counsellorId) {
        Enquiry enquiry = new Enquiry();
        if (enquiryDto.getEnquiryId() != null) {
            enquiry = enquiryRepo.findById(enquiryDto.getEnquiryId()).orElseThrow();
        }
        BeanUtils.copyProperties(enquiryDto, enquiry);
        Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
        enquiry.setCounsellor(counsellor);
        try {
            Enquiry savedEntity = enquiryRepo.save(enquiry);
            return savedEntity.getEnquiryId() != null;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<EnquiryDto> viewEnquiry(Integer counsellorId) {

        List<Enquiry> enquiryList = enquiryRepo.findByCounsellorCounsellorId(counsellorId);
        List<EnquiryDto> dtoEnquiryList = new ArrayList<>();

        enquiryList.forEach(e -> {
            EnquiryDto enquiryDto = new EnquiryDto();
            BeanUtils.copyProperties(e, enquiryDto);
            dtoEnquiryList.add(enquiryDto);
        });
        return dtoEnquiryList;
    }

    @Override
    public List<EnquiryDto> filterEnquiry(EnquiryDto enquiryDto, Integer counsellorId) {
        Enquiry enquiry = new Enquiry();

        if (enquiryDto.getClassMode() != null && !enquiryDto.getClassMode().equals("")) {
            enquiry.setClassMode(enquiryDto.getClassMode());
        }
        if (enquiryDto.getCourse() != null && !enquiryDto.getCourse().equals("")) {
            enquiry.setCourse(enquiryDto.getCourse());
        }
        if (enquiryDto.getStatus() != null && !enquiryDto.getStatus().equals("")) {
            enquiry.setStatus(enquiryDto.getStatus());
        }
        Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
        enquiry.setCounsellor(counsellor);
        List<Enquiry> enquiryList = enquiryRepo.findAll(Example.of(enquiry));
        List<EnquiryDto> dtoEnquiryList = new ArrayList<>();
        enquiryList.forEach(e -> {
            EnquiryDto dto = new EnquiryDto();
            BeanUtils.copyProperties(e, dto);
            dtoEnquiryList.add(dto);
        });
        return dtoEnquiryList;
    }

    @Override
    public EnquiryDto getEnquiry(Integer enqId) {
        Enquiry enquiry = enquiryRepo.findById(enqId)
                .orElseThrow(() -> new RuntimeException("Enquiry not found with ID: " + enqId));

        EnquiryDto enquiryDto = new EnquiryDto();
        BeanUtils.copyProperties(enquiry, enquiryDto);
        return enquiryDto;
    }
}
