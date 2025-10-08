package com.clonutemployee.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clonutemployee.entities.employye;


public interface IEmpPersistence extends JpaRepository<employye, Long>{

}
