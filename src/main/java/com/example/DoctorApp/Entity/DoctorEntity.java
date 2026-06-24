package com.example.DoctorApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "doctors")
public class DoctorEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer doctorId;
	
	@NotBlank
	@Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
	private String doctorName;
	
	@Min(value = 25, message = "Minimum age is 25")
	@Max(value = 60, message = "Maximum age is 60")
	private int doctorAge;
	
	@NotBlank
	private String doctorSpeciality;
	
	@Min(value = 1000, message = "Salary must be greater than 1000")
	private int doctorSalary;
	
	private int hospitalID;

	public DoctorEntity(@NotBlank @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters") String doctorName,
			@Min(value = 25, message = "Minimum age is 25") @Max(value = 60, message = "Maximum age is 60") int doctorAge,
			@NotBlank String doctorSpeciality,
			@Min(value = 1000, message = "Salary must be greater than 1000") int doctorSalary, int hospitalID) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.doctorAge = doctorAge;
		this.doctorSpeciality = doctorSpeciality;
		this.doctorSalary = doctorSalary;
		this.hospitalID = hospitalID;
	}

	public DoctorEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public int getDoctorAge() {
		return doctorAge;
	}

	public void setDoctorAge(int doctorAge) {
		this.doctorAge = doctorAge;
	}

	public String getDoctorSpeciality() {
		return doctorSpeciality;
	}

	public void setDoctorSpeciality(String doctorSpeciality) {
		this.doctorSpeciality = doctorSpeciality;
	}

	public int getDoctorSalary() {
		return doctorSalary;
	}

	public void setDoctorSalary(int doctorSalary) {
		this.doctorSalary = doctorSalary;
	}

	public int getHospitalID() {
		return hospitalID;
	}

	public void setHospitalID(int hospitalID) {
		this.hospitalID = hospitalID;
	}

	
}