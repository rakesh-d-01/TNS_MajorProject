package com.example.ShoppingMall.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ShoppingMall.entity.Malladmin;
import com.example.ShoppingMall.service.Malladminservice;


@RestController
public class Malladmincontroller {
	@Autowired
	private Malladminservice ss;
	
	@PostMapping("/addMalladmins")
	public Malladmin registerMalladmin(@RequestBody Malladmin m) {
		return ss.registerMalladmin(m);
	}
	
	@GetMapping("/addMalladmins")
	public List<Malladmin> getMalladmin(){
		return ss.getMalladmin();
	}
	
	@DeleteMapping("/deleteMalladmins/{adminId}")
	public void deleteMalladmin(@PathVariable ("adminId") Integer id) {
		ss.deleteMalladmin(id);
	}

}
