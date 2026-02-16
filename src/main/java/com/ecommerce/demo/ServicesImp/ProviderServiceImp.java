package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.ProviderService;
import com.ecommerce.demo.entity.Provider;
import com.ecommerce.demo.repository.ProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProviderServiceImp implements ProviderService {

    private final ProviderRepository providerRepository;

    public ProviderServiceImp(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    @Override
    public Provider save(Provider provider) {
        Provider saved = providerRepository.save(provider);
        return saved;
    }

    @Override
    public Provider update(Provider provider, long id) {
        Provider providerFind = providerRepository.findById(id).orElse(null);
        providerFind.setCompanyName(provider.getCompanyName());
        providerFind.setPhone(provider.getPhone());

        Provider update = providerRepository.save(providerFind);
        return update;
    }

    @Override
    public List<Provider> findAll() {
        return providerRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Provider providerFind = providerRepository.findById(id).orElse(null);
        providerRepository.deleteById(providerFind.getId());
    }

    @Override
    public Provider findById(long id) {
        Provider providerFind = providerRepository.findById(id).orElse(null);
        return providerFind;
    }
}
