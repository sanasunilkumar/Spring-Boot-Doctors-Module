package com.sana.Doctor.Service;

import java.util.List;

import com.sana.Doctor.Entity.doctor;

public interface doctorServiceInterface {

	
	public doctor insertdata(doctor d);
	public doctor updatedata(doctor d);
	public void deletedata(doctor d);
	public List<doctor> findall();
	public doctor findbyId(int id);
	public List<doctor> findByPateintid(int patientid);
}
