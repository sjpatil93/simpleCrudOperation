package com.employee.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.demo.entity.Information;
@Repository
public interface repository extends JpaRepository<Information, Integer>{

}
