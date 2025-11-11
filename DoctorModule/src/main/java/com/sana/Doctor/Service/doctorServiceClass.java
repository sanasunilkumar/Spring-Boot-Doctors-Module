package com.sana.Doctor.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sana.Doctor.Entity.doctor;
import com.sana.Doctor.Repository.doctorRepositoryInterface;

@Service
public class doctorServiceClass implements doctorServiceInterface {

	@Autowired
	private doctorRepositoryInterface dr;
	@Override
	public doctor insertdata(doctor d) {
		// TODO Auto-generated method stub
		return dr.save(d);
	}

	@Override
	public doctor updatedata(doctor d) {
		// TODO Auto-generated method stub
		return dr.save(d);
	}

	@Override
	public void deletedata(doctor d) {
		// TODO Auto-generated method stub
		dr.delete(d);

	}

	@Override
	public List<doctor> findall() {
		// TODO Auto-generated method stub
		List<doctor> dc=dr.findAll();
		return dc;
	}

	@Override
	public doctor findbyId(int id) {
		// TODO Auto-generated method stub
		doctor d=dr.findById(id).get();
		return d;
	}

	@Override
	public List<doctor> findByPateintid(int patientid) {
		// TODO Auto-generated method stub
		return dr.findByPatientid(patientid);
	}

}
