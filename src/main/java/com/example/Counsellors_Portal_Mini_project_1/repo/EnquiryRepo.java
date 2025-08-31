package com.example.Counsellors_Portal_Mini_project_1.repo;

import com.example.Counsellors_Portal_Mini_project_1.beans.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {
    List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);
}
