package com.excelr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.entity.Laptops;
import com.excelr.entity.Mobiles;
import com.excelr.entity.Watches;
import com.excelr.repo.LaptopsRepo;
import com.excelr.repo.MobilesRepo;
import com.excelr.repo.WatchesRepo;

@Service
public class ExcelrService {
	
	@Autowired
	private LaptopsRepo repo1;
	
	@Autowired
	private MobilesRepo repo2;
	
	@Autowired
	private WatchesRepo repo3;
	
	
	public List<Laptops> getAllLaptops(){
		return repo1.findAll();
	}
	
	public List<Mobiles> getAllMobiles(){
		return repo2.findAll();
	}
	public List<Watches> getAllWatches(){
		return repo3.findAll();
	}
	
}
