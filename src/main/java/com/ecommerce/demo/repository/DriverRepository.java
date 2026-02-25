package com.ecommerce.demo.repository;

import com.ecommerce.demo.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    boolean existsByUser_Id(Long userId);
    boolean existsByUser_IdAndIdNot(Long userId, Long id);
}
