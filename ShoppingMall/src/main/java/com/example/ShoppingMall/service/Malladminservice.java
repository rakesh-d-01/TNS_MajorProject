package com.example.ShoppingMall.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ShoppingMall.entity.Malladmin;
import com.example.ShoppingMall.repository.Malladminrepo;


@Service
public class Malladminservice {
	@Autowired
	private Malladminrepo sr;
	
	//create
	public Malladmin registerMalladmin(Malladmin m) {
		return sr.save(m);
	}
	
	// read
	public List<Malladmin> getMalladmin(){
		return(List<Malladmin>) sr.findAll();
	}
	
	//delete
	public void deleteMalladmin(Integer id) {
		sr.deleteById(id);
	}
	

}
