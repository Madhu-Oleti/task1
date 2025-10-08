package com.clonutemployee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.clonutemployee.entities.*;

@Component
public class empService {
	
	@Autowired
	IEmpPersistence employee;
 
	public List<employye> getEmployee() {
		return employye.findAll();
	}
	
	public employye createEmployye(employye payload) {
		return employye.save(payload);
	}
}
