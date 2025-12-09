package com.driverManagement.DriverManagement.services;

import com.driverManagement.DriverManagement.Dto.DriverResponseDto;
import com.driverManagement.DriverManagement.Dto.DriverSaveDto;
import com.driverManagement.DriverManagement.Dto.DriverUpdateDto;
import com.driverManagement.DriverManagement.models.Driver;
import com.driverManagement.DriverManagement.repository.DriverRepository;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private ModelMapper modelMapper;

    public DriverResponseDto saveDriver(DriverSaveDto dto) {

        Driver driver = modelMapper.map(dto, Driver.class);
        driver.setIsDelete(false); // default

        Driver savedDriver = driverRepository.save(driver);

        return modelMapper.map(savedDriver, DriverResponseDto.class);
    }

    public DriverResponseDto updateDriver(int driverId, DriverUpdateDto dto) {

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        modelMapper.map(dto, driver);

        Driver updated = driverRepository.save(driver);

        return modelMapper.map(updated, DriverResponseDto.class);
    }

    public DriverResponseDto getDriverById(int driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        return modelMapper.map(driver, DriverResponseDto.class);
    }

    public List<DriverResponseDto> getAllDrivers() {
        List<Driver> drivers = driverRepository.getAllDrivers();
        return modelMapper.map(drivers, new TypeToken<List<DriverResponseDto>>() {}.getType());

    }

    public void deleteDriver(int driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setIsDelete(true);
        driverRepository.save(driver);
    }
}
