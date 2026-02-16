package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.DriverService;
import com.ecommerce.demo.entity.Driver;
import com.ecommerce.demo.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverServiceImp implements DriverService {

    private final DriverRepository driverRepository;

    public DriverServiceImp(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    @Override
    public Driver save(Driver driver) {
        Driver saved = driverRepository.save(driver);
        return saved;
    }

    @Override
    public Driver update(Driver driver, long id) {
        Driver driverFind = driverRepository.findById(id).orElse(null);
        driverFind.setLicenseNumber(driver.getLicenseNumber());
        driverFind.setUser(driver.getUser());

        Driver update = driverRepository.save(driverFind);
        return update;
    }

    @Override
    public List<Driver> findAll() {
        return driverRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Driver driverFind = driverRepository.findById(id).orElse(null);
        driverRepository.deleteById(driverFind.getId());
    }

    @Override
    public Driver findById(long id) {
        Driver driverFind = driverRepository.findById(id).orElse(null);
        return driverFind;
    }
}
