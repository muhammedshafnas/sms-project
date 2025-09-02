package com.example.sms;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "addresults")
public class addResult {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "regno")
	private String registernumber;
	
	@Column(name = "aws")

	private String aws;
	
	@Column(name = "azws")

	private String azws;
	
	@Column(name = "was")

	private String was;
	
	@Column(name = "pv")
	private String pv;
	
	@Column(name = "awslab")

	private String awslab;


	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getRegisternumber() {
		return registernumber;
	}
	
	public void setRegisternumber(String registernumber) {
		this.registernumber = registernumber;
	}
	
	
	public String getAws() {
		return aws;
	}
	
	public void setAws(String aws) {
		this.aws = aws;
	}
	
	public String getAzws() {
		return azws;
	}
	
	public void setAzws(String azws) {
		this.azws = azws;
	}
	
	public String getWas() {
		return was;
	}
	
	public void setWas(String was) {
		this.was = was;
	}
	
	public String getPv() {
		return pv;
	}
	
	public void setPv(String pv) {
		this.pv = pv;
	}
	
	public String getAwslab() {
		return awslab;
	}
	
	public void setAwslab(String awslab) {
		this.awslab = awslab;
	}




}
