package com.ecommerce.demo.repository;

import com.ecommerce.demo.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderRepository extends JpaRepository<Provider, Long> {

}
