package com.ecommerce.demo.controller;

import com.ecommerce.demo.Services.DriverService;
import com.ecommerce.demo.entity.Driver;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/drivers/")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("save")
    public ResponseEntity<Driver> create(@RequestBody Driver driver) {
        Driver saved = driverService.save(driver);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("findAll")
    public List<Driver> list() {
        return driverService.findAll();
    }

    @PutMapping("update/{id}")
    public ResponseEntity<Driver> update(
            @PathVariable("id") long id,
            @RequestBody Driver driver) {

        Driver update = driverService.update(driver, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(update);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable("id") long id) {
        driverService.delete(id);
    }

    @GetMapping("findById/{id}")
    public ResponseEntity<Driver> getById(@PathVariable("id") long id) {
        Driver driverFind = driverService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(driverFind);
    }
}
