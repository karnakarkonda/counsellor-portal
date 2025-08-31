package com.example.Counsellors_Portal_Mini_project_1.controlller;

import com.example.Counsellors_Portal_Mini_project_1.dto.CounsellorDto;
import com.example.Counsellors_Portal_Mini_project_1.service.CounsellorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class CounsellorController {
    @Autowired
    private CounsellorService counsellorService;


    @PostMapping("/reg")
    public ResponseEntity<Map<String, String>> counsellorRegister(@RequestBody CounsellorDto counsellorDto) {
        Map<String, String> response = new HashMap<>();
        if (counsellorService.isEmailExists(counsellorDto.getEmail())) {
            response.put("message", "Email already exists");
            return ResponseEntity.badRequest().body(response);
        }
        boolean saved = counsellorService.registration(counsellorDto);
        if (saved) {
            response.put("message", "success");
            return ResponseEntity.ok(response);
        } else {
            response.put("message", "failed");
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/login")
    public CounsellorDto counsellorLogin(@RequestBody CounsellorDto counsellorDto) {
        return counsellorService.login(
                counsellorDto.getEmail(), counsellorDto.getPassword()
        );
    }


}
