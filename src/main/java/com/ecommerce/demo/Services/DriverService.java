package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.Driver;

import java.util.List;

public interface DriverService {

    Driver save(Driver driver);

    Driver update(Driver driver, long id);

    List<Driver> findAll();

    void delete(long id);

    Driver findById(long id);
}
