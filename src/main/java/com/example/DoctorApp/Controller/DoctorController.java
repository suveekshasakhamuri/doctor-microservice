package com.example.DoctorApp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DoctorApp.DTO.DoctorDTO;
import com.example.DoctorApp.Entity.DoctorEntity;
import com.example.DoctorApp.Service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	
	@Autowired
	DoctorService doctorService;
	
	@PostMapping("/create")
	public String recieveData(@RequestBody DoctorEntity doctorDetails)
	{
		return doctorService.createDoctor(doctorDetails);
	}
	
	@GetMapping("/all")
	public List<DoctorEntity> getAllDoctors() {
	    return doctorService.readAllDoctors();
	}
	
	@GetMapping("/{id}")
	public ArrayList readParticularDoctor(@PathVariable int id)
	{
		return doctorService.readParticularDoctor(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteDoctor(@PathVariable int id) {
	    doctorService.deleteDoctor(id);
	    return "Doctor deleted successfully!";
	}

}
