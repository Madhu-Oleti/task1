package com.clonutemployee.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "EMPLOYEE")

public class employye {

	@Id
	@Column(nullable = false, name = "ID")
	@GeneratedValue(strategy = GenerationType.AUTO)
	public Long id;
	@Column(nullable = false, name = "NAME")
	public String name;
	@Column(nullable = false, name = "ADDRESS_OFFICE")
	public String address_office;
	@Column(nullable = false, name = "ADDRESS_HOME")
	public String address_home;
	@Column(nullable = false, name = "EMAIL")
	public String email;
	@Column(nullable = false, name = "EXPERIENCE")
	public String experience;

	public employye() {

	}

	public employye(Long id, String name, String address_office, String address_home, String email, String experience) {
		super();
		this.id = id;
		this.name = name;
		this.address_office = address_office;
		this.address_home = address_home;
		this.email = email;
		this.experience = experience;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress_office() {
		return address_office;
	}

	public void setAddress_office(String address_office) {
		this.address_office = address_office;
	}

	public String getAddress_home() {
		return address_home;
	}

	public void setAddress_home(String address_home) {
		this.address_home = address_home;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	
	}

	public static List<employye> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	public static employye save(employye payload) {
		// TODO Auto-generated method stub
		return null;
	}

}
