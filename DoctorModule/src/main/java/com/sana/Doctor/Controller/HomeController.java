package com.sana.Doctor.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sana.Doctor.Entity.doctor;
import com.sana.Doctor.EurekaClient.Patient;
import com.sana.Doctor.EurekaClient.PatientInterface;
import com.sana.Doctor.Service.doctorServiceInterface;

@RestController
public class HomeController {

	@Autowired
	private PatientInterface pr;
	@Autowired
	private doctorServiceInterface ds;
	
	@GetMapping("/docs")
	public List<doctor> getall()
	{
		List<doctor> dl=ds.findall();
		return dl;
	}
	
	@GetMapping("/docs/{id}")
	public doctor getbyId(@PathVariable("id") int id)
	{
		return ds.findbyId(id);
	}
	
	@PostMapping("/docs")
	public doctor insertdoctor(@RequestBody doctor d)
	{
		Patient p=pr.getDetails(d.getPatientid());
		System.out.println(p);
		doctor da=ds.insertdata(d);
		return da;
	}
	
	@DeleteMapping("/docs/{id}")
	public void deletedoc(@PathVariable("id") int id)
	{
		doctor d=ds.findbyId(id);
		ds.deletedata(d);
	}
	
	@PutMapping("/docs")
	public doctor updatedoc(@RequestBody doctor d)
	{
		doctor da=ds.updatedata(d);
		return da;
	}
	
}
