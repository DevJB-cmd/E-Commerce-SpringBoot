package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.OrderService;
import com.ecommerce.demo.entity.Client;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.repository.ClientRepository;
import com.ecommerce.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;

    public OrderServiceImp(OrderRepository orderRepository, ClientRepository clientRepository) {
        this.orderRepository = orderRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public Order save(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Commande invalide.");
        }
        order.setId(null);
        if (order.getClient() == null || order.getClient().getId() == null) {
            throw new IllegalArgumentException("Le client est obligatoire.");
        }
        Client client = clientRepository.findById(order.getClient().getId())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable."));
        order.setClient(client);
        Order saved = orderRepository.save(order);
        return saved;
    }

    @Override
    public Order update(Order order, long id) {
        Order orderFind = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Commande introuvable."));
        orderFind.setOrderDate(order.getOrderDate());
        orderFind.setStatus(order.getStatus());
        if (order.getClient() == null || order.getClient().getId() == null) {
            throw new IllegalArgumentException("Le client est obligatoire.");
        }
        Client client = clientRepository.findById(order.getClient().getId())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable."));
        orderFind.setClient(client);

        Order update = orderRepository.save(orderFind);
        return update;
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Order orderFind = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Commande introuvable."));
        orderRepository.deleteById(orderFind.getId());
    }

    @Override
    public Order findById(long id) {
        Order orderFind = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Commande introuvable."));
        return orderFind;
    }
}
