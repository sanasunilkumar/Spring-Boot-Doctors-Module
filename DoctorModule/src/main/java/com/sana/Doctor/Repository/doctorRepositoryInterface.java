package com.sana.Doctor.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sana.Doctor.Entity.doctor;

public interface doctorRepositoryInterface extends JpaRepository<doctor,Integer> {

	public List<doctor> findByPatientid(int patientid);
}
