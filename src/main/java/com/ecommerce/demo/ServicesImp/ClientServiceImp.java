package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.ClientService;
import com.ecommerce.demo.entity.Client;
import com.ecommerce.demo.entity.User;
import com.ecommerce.demo.repository.ClientRepository;
import com.ecommerce.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImp implements ClientService {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public ClientServiceImp(ClientRepository clientRepository, UserRepository userRepository) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Client save(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client invalide.");
        }
        client.setId(null);
        if (client.getUser() == null || client.getUser().getId() == null) {
            throw new IllegalArgumentException("L'utilisateur est obligatoire.");
        }
        User user = userRepository.findById(client.getUser().getId())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable."));
        client.setUser(user);
        Client saved = clientRepository.save(client);
        return saved;
    }

    @Override
    public Client update(Client client, long id) {
        Client clientFind = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable."));
        clientFind.setAddress(client.getAddress());
        if (client.getUser() == null || client.getUser().getId() == null) {
            throw new IllegalArgumentException("L'utilisateur est obligatoire.");
        }
        User user = userRepository.findById(client.getUser().getId())
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable."));
        clientFind.setUser(user);

        Client update = clientRepository.save(clientFind);
        return update;
    }

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Client clientFind = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable."));
        clientRepository.deleteById(clientFind.getId());
    }

    @Override
    public Client findById(long id) {
        Client clientFind = clientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable."));
        return clientFind;
    }
}
