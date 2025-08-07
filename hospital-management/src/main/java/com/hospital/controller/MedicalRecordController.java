package com.hospital.controller;

import com.hospital.entity.MedicalRecord;
import com.hospital.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordRepository medicalRecordRepo;

    @PostMapping
    public MedicalRecord addRecord(@RequestBody MedicalRecord record) {
        return medicalRecordRepo.save(record);
    }

    @GetMapping
    public List<MedicalRecord> getAllRecords() {
        return medicalRecordRepo.findAll();
    }
}
