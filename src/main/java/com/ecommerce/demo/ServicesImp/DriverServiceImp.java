package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.DriverService;
import com.ecommerce.demo.entity.Driver;
import com.ecommerce.demo.entity.User;
import com.ecommerce.demo.repository.DriverRepository;
import com.ecommerce.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class DriverServiceImp implements DriverService {

    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public DriverServiceImp(DriverRepository driverRepository, UserRepository userRepository) {
        this.driverRepository = driverRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Driver save(Driver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Chauffeur invalide.");
        }
        driver.setId(null);
        if (driver.getUser() == null || driver.getUser().getId() == null) {
            throw new IllegalArgumentException("L'utilisateur est obligatoire.");
        }
        User user = userRepository.findById(driver.getUser().getId())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable."));
        if (driverRepository.existsByUser_Id(user.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cet utilisateur est deja associe a un chauffeur.");
        }
        driver.setUser(user);
        Driver saved = driverRepository.save(driver);
        return saved;
    }

    @Override
    public Driver update(Driver driver, long id) {
        Driver driverFind = driverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chauffeur introuvable."));
        driverFind.setLicenseNumber(driver.getLicenseNumber());
        if (driver.getUser() == null || driver.getUser().getId() == null) {
            throw new IllegalArgumentException("L'utilisateur est obligatoire.");
        }
        User user = userRepository.findById(driver.getUser().getId())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable."));
        if (driverRepository.existsByUser_IdAndIdNot(user.getId(), driverFind.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cet utilisateur est deja associe a un autre chauffeur.");
        }
        driverFind.setUser(user);

        Driver update = driverRepository.save(driverFind);
        return update;
    }

    @Override
    public List<Driver> findAll() {
        return driverRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Driver driverFind = driverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chauffeur introuvable."));
        driverRepository.deleteById(driverFind.getId());
    }

    @Override
    public Driver findById(long id) {
        Driver driverFind = driverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Chauffeur introuvable."));
        return driverFind;
    }
}
