package com.example.Counsellors_Portal_Mini_project_1.service.impl;

import com.example.Counsellors_Portal_Mini_project_1.beans.Counsellor;
import com.example.Counsellors_Portal_Mini_project_1.dto.CounsellorDto;
import com.example.Counsellors_Portal_Mini_project_1.repo.CounsellorRepo;
import com.example.Counsellors_Portal_Mini_project_1.service.CounsellorService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CounsellorServiceImpl implements CounsellorService {

    @Autowired
    private CounsellorRepo counsellorRepo;

    @Override
    public CounsellorDto login(String email, String pwd) {
        Optional<Counsellor> entity = counsellorRepo.findByEmail(email);
        if (entity.isPresent()) {
            if (pwd.equalsIgnoreCase(entity.get().getPassword())) {
                CounsellorDto counsellorDto = new CounsellorDto();
                BeanUtils.copyProperties(entity.get(), counsellorDto);
                return counsellorDto;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    @Override
    public boolean registration(CounsellorDto counsellorDto) {
        Counsellor counsellor = new Counsellor();
        BeanUtils.copyProperties(counsellorDto, counsellor);
        try {
            Counsellor savedEntity = counsellorRepo.save(counsellor);
            if (savedEntity.getCounsellorId() != null) {
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }

    }

    @Override
    public boolean isEmailExists(String email) {
        return counsellorRepo.findByEmail(email).isPresent();
    }
}
