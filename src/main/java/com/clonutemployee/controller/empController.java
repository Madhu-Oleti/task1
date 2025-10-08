package com.clonutemployee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clonutemployee.entities.employye;
import com.clonutemployee.service.empService;

@RestController
public class empController {

	@Autowired
	empService empSrv;

	@RequestMapping("/employees")
	public List<employye> getEmployye() {
		return empSrv.getEmployee();
	}

	@PostMapping("/employyes")
	public employye createEmployye(@RequestBody employye payload) {
		return empSrv.createEmployye(payload);
	}

}
