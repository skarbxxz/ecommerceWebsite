package com.excelr.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.excelr.entity.Mobiles;

@Repository
public interface MobilesRepo extends JpaRepository<Mobiles, Integer> {

}
