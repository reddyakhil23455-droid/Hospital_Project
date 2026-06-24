package com.example.HospitalDemo.HospitalController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.HospitalDemo.HospitalEntity.HospitalEntity;
import com.example.HospitalDemo.HospitalService.HospitalService;

@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // Save Hospital
    @PostMapping("/save")
    public HospitalEntity saveHospital(@RequestBody HospitalEntity hospital) {

        return hospitalService.saveHospital(hospital);
    }

    // Get Hospital By Id
    @GetMapping("/{hospitalId}")
    public HospitalEntity getHospitalById(
            @PathVariable Integer hospitalId) {

        return hospitalService.getHospitalById(hospitalId);
    }

    // Test API
    @GetMapping("/test")
    public String test() {

        return "Hospital API Working";
    }

}