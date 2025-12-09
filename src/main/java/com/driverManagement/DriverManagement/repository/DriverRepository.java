package com.driverManagement.DriverManagement.repository;

import com.driverManagement.DriverManagement.Dto.DriverResponseDto;
import com.driverManagement.DriverManagement.models.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver, Integer> {
    @Query(value = "select * from drivers where is_delete=false", nativeQuery = true)
    List<Driver> getAllDrivers();

}
