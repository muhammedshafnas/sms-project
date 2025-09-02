package com.example.sms;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "addstudent")
public class addStudent {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private Long id;
	@Column(name = "course")
	
	private String course;
	@Column(name = "fullname")

	private String fullname;
	@Column(name = "regno")

	private String registernumber;
	@Column(name = "father")

	private String fathersname;
	@Column(name = "department")

	private String department;
	@Column(name = "gender")

	private String gender;
	
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getCourse() {
		return course;
	}
	
	public void setCourse(String course) {
		this.course = course;
	}
	public String getFullname() {
		return fullname;
	}
	
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	
	public String getRegisternumber() {
		return registernumber;
	}
	
	public void setRegisternumber(String registernumber) {
		this.registernumber = registernumber;
	}
	
	public String getFathersname() {
		return fathersname;
	}
	
	public void setFathersname(String fathersname) {
		this.fathersname = fathersname;
	}
	
	public String getDepartment() {
		return department;
	}
	
	public void setDepartment(String departmen) {
		this.department = departmen;
	}
	
	public String getGender() {
		return gender;
	}
	
	public void setGender(String gender) {
		this.gender = gender;
	}
}
