package com.example.DoctorApp.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.DoctorApp.DTO.DoctorDTO;
import com.example.DoctorApp.DTO.HospitalDTO;
import com.example.DoctorApp.Entity.DoctorEntity;
import com.example.DoctorApp.Repository.DoctorRepository;


@Service
public class DoctorService {
	@Autowired
	DoctorRepository doctorRepository;
	
	@Autowired
	RestTemplate template;
	
	@Autowired
	WebClient webClient;
	
	public String createDoctor(DoctorEntity doctor) {
        doctorRepository.save(doctor);
        return "Doctor record created successfully!";
    }
	public List<DoctorEntity> readAllDoctors() {
	    return doctorRepository.findAll();
	}
	
	public ArrayList readParticularDoctor(int id) {
		DoctorEntity doctorInfo=doctorRepository.findById(id).orElse(null);
		
		DoctorDTO dto=new DoctorDTO();
		
		dto.setDoctorID(doctorInfo.getDoctorId());
		dto.setDoctorName(doctorInfo.getDoctorName());
		dto.setDoctorAge(doctorInfo.getDoctorAge());
		dto.setDoctorSpecilaity(doctorInfo.getDoctorSpeciality());
		dto.setHospitalID(doctorInfo.getHospitalID());
		
		int receivedHospitalID = doctorInfo.getHospitalID();
		
		HospitalDTO HospitalDetails=template.getForEntity("http://HospitalApp/hospital/id/"+receivedHospitalID,HospitalDTO.class).getBody();
		ArrayList allDetails=new ArrayList<>();
		allDetails.add(dto);
		allDetails.add(HospitalDetails);
		
		return allDetails;
	}
	
	
//	public ArrayList readParticularDoctor(int id) {
//		DoctorEntity doctorInfo=doctorRepository.findById(id).orElse(null);
//		
//		DoctorDTO dto=new DoctorDTO();
//		
//		dto.setDoctorID(doctorInfo.getDoctorId());
//		dto.setDoctorName(doctorInfo.getDoctorName());
//		dto.setDoctorAge(doctorInfo.getDoctorAge());
//		dto.setDoctorSpecilaity(doctorInfo.getDoctorSpeciality());
//		dto.setHospitalID(doctorInfo.getHospitalID());
//		
//		int receivedHospitalID = doctorInfo.getHospitalID();
//		
//		HospitalDTO HospitalDetails=WebClient.create().get().uri("http://localhost:8080/hospital/id/"+receivedHospitalID).retrieve().bodyToMono(HospitalDTO.class).block();
//		
//		ArrayList allDetails=new ArrayList<>();
//		allDetails.add(dto);
//		allDetails.add(HospitalDetails);
//		
//		return allDetails;
//	}
	
	public void deleteDoctor(int id) {
	    doctorRepository.deleteById(id);
	}
}
