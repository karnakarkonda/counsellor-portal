package com.example.Counsellors_Portal_Mini_project_1.controlller;

import com.example.Counsellors_Portal_Mini_project_1.dto.DashboardDto;
import com.example.Counsellors_Portal_Mini_project_1.dto.EnquiryDto;
import com.example.Counsellors_Portal_Mini_project_1.service.EnquiryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @GetMapping("/dashboard/{cid}")
    public DashboardDto getDashBoardInfo(@PathVariable("cid") Integer counsellorId) {
        return enquiryService.getDashBoardInfo(counsellorId);
    }

    @PostMapping("/upsert/{cid}")
    public boolean upsertEnquiry(@RequestBody EnquiryDto enquiryDto, @PathVariable("cid") Integer counsellorId) {
        return enquiryService.upsertEnquiry(enquiryDto, counsellorId);
    }

    @GetMapping("/view/{id}")
    public List<EnquiryDto> viewEnquiry(@PathVariable("id") Integer counsellorId) {
        return enquiryService.viewEnquiry(counsellorId);
    }

    @PostMapping("/filter/{id}")
    public List<EnquiryDto> filterEnquiry(@RequestBody EnquiryDto enquiryDto, @PathVariable("id") Integer counsellorId) {
        return enquiryService.filterEnquiry(enquiryDto, counsellorId);
    }

    @GetMapping("/{id}")
    public EnquiryDto getEnquiry(@PathVariable("id") Integer counsellorId) {
        return enquiryService.getEnquiry(counsellorId);
    }
}
