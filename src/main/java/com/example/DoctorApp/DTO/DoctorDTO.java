package com.example.DoctorApp.DTO;

public class DoctorDTO {

	private Integer doctorID;
	private String doctorName;
	private int doctorAge;
	private String doctorSpecilaity;
	private int hospitalID;
	public DoctorDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DoctorDTO(int doctorID, String doctorName, int doctorAge, String doctorSpecilaity, int hospitalID) {
		super();
		this.doctorID = doctorID;
		this.doctorName = doctorName;
		this.doctorAge = doctorAge;
		this.doctorSpecilaity = doctorSpecilaity;
		this.hospitalID = hospitalID;
	}
	public int getDoctorID() {
		return doctorID;
	}
	public void setDoctorID(int doctorID) {
		this.doctorID = doctorID;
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
	public String getDoctorSpecilaity() {
		return doctorSpecilaity;
	}
	public void setDoctorSpecilaity(String doctorSpecilaity) {
		this.doctorSpecilaity = doctorSpecilaity;
	}
	public int getHospitalID() {
		return hospitalID;
	}
	public void setHospitalID(int hospitalID) {
		this.hospitalID = hospitalID;
	}
	
	
	
	
}
