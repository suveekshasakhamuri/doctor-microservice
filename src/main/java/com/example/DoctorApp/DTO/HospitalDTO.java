package com.example.DoctorApp.DTO;

public class HospitalDTO {

	private int hospitalID;
	private String hospitalName;
	private String hospitalLocation;
	private String hospitalContact;
	public HospitalDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HospitalDTO(int hospitalID, String hospitalName, String hospitalLocation) {
		super();
		this.hospitalID = hospitalID;
		this.hospitalName = hospitalName;
		this.hospitalLocation = hospitalLocation;
	}
	public int getHospitalID() {
		return hospitalID;
	}
	public void setHospitalID(int hospitalID) {
		this.hospitalID = hospitalID;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getHospitalLocation() {
		return hospitalLocation;
	}
	public void setHospitalLocation(String hospitalLocation) {
		this.hospitalLocation = hospitalLocation;
	}
	
	
}
