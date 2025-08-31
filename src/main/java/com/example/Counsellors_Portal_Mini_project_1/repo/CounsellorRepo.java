package com.example.Counsellors_Portal_Mini_project_1.repo;

import com.example.Counsellors_Portal_Mini_project_1.beans.Counsellor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CounsellorRepo extends JpaRepository<Counsellor, Integer> {

    public Optional<Counsellor> findByEmail(String email);

    // select * from counsellor where email=:email and pwd=:pwd;
//    public Optional<Counsellor> findByEmailAndPwd(String email,String pwd);
}
