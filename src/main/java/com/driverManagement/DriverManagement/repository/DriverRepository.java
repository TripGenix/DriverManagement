package com.driverManagement.DriverManagement.repository;

import com.driverManagement.DriverManagement.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Integer> {

}
