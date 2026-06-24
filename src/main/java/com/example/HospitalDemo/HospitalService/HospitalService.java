package com.example.HospitalDemo.HospitalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HospitalDemo.HospitalEntity.HospitalEntity;
import com.example.HospitalDemo.HospitalRepository.HospitalRepository;

@Service
public class HospitalService {

    @Autowired
    private HospitalRepository hospitalRepo;

    // Save Hospital
    public HospitalEntity saveHospital(HospitalEntity hospital) {

        return hospitalRepo.save(hospital);
    }

    // Get Hospital By Id
    public HospitalEntity getHospitalById(Integer hospitalId) {

        return hospitalRepo.findById(hospitalId).orElse(null);
    }

}