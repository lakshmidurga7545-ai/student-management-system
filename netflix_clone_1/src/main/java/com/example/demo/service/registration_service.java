package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registration_service {
	public String registration(com.example.demo.models.registration r);
	public String registrations(List<registration> re);
	public String deletebyid(Integer id);
	public String deletebyemail(String email);
	public String deletebymobilenum(Long mobilenum);
	public String deletebyusername(String username);
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id);
	public registration registrationdatabyemail(Long mobilenumber);
	public registration registrationdatabyusername(String username);
	public registration registrationdatabymobilenum(Long mobilenum);
	String deletebymobilenumber(Long mobilenumber);
	String deletebyEmail(String email);
	com.example.demo.models.registration registrationdatabyemail(String email);
	public List<com.example.demo.models.registration> getalldetails();
	com.example.demo.models.registration registrationbyemail(String email);
	com.example.demo.models.registration registrationdatabymobilenumber(Long mobilenumber);
	

}