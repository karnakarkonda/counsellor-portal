package com.example.Counsellors_Portal_Mini_project_1.service;

import com.example.Counsellors_Portal_Mini_project_1.dto.CounsellorDto;

public interface CounsellorService {

    public CounsellorDto login(String email, String pwd);

    public boolean registration(CounsellorDto counsellorDto);

    public boolean isEmailExists(String email);

}
