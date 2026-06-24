package com.example.HospitalDemo.HospitalRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HospitalDemo.HospitalEntity.*;

@Repository
public interface HospitalRepository extends JpaRepository<HospitalEntity, Integer>
{

}