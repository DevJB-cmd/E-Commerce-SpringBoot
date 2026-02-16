package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.Provider;

import java.util.List;

public interface ProviderService {

    Provider save(Provider provider);

    Provider update(Provider provider, long id);

    List<Provider> findAll();

    void delete(long id);

    Provider findById(long id);
}
