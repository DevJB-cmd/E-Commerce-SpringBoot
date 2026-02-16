package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.ClientService;
import com.ecommerce.demo.entity.Client;
import com.ecommerce.demo.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImp implements ClientService {

    private final ClientRepository clientRepository;

    public ClientServiceImp(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public Client save(Client client) {
        Client saved = clientRepository.save(client);
        return saved;
    }

    @Override
    public Client update(Client client, long id) {
        Client clientFind = clientRepository.findById(id).orElse(null);
        clientFind.setAddress(client.getAddress());
        clientFind.setUser(client.getUser());

        Client update = clientRepository.save(clientFind);
        return update;
    }

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Client clientFind = clientRepository.findById(id).orElse(null);
        clientRepository.deleteById(clientFind.getId());
    }

    @Override
    public Client findById(long id) {
        Client clientFind = clientRepository.findById(id).orElse(null);
        return clientFind;
    }
}
