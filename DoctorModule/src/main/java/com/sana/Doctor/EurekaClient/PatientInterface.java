package com.sana.Doctor.EurekaClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("APIGateWay")
public interface PatientInterface {
	
	@GetMapping("Patient/users/{id}")
	public Patient getDetails(@PathVariable("id") int id);

}
