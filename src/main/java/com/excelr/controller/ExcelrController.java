package com.excelr.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.entity.Laptops;
import com.excelr.entity.Mobiles;
import com.excelr.entity.Watches;
import com.excelr.service.ExcelrService;

@RestController
@CrossOrigin(origins = "http://localhost:5174")
public class ExcelrController {
	
	@Autowired
	private ExcelrService service;
	
	
	@GetMapping("/laptops")
	public List<Laptops> getLaptops(){
		return service.getAllLaptops();
	}
	@GetMapping("/mobiles")
	public List<Mobiles> getMobiles(){
		return service.getAllMobiles();
	}
	@GetMapping("/watches")
	public List<Watches> getWatches(){
		return service.getAllWatches();
	}
}
