package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.OrderService;
import com.ecommerce.demo.entity.Order;
import com.ecommerce.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImp(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order save(Order order) {
        Order saved = orderRepository.save(order);
        return saved;
    }

    @Override
    public Order update(Order order, long id) {
        Order orderFind = orderRepository.findById(id).orElse(null);
        orderFind.setOrderDate(order.getOrderDate());
        orderFind.setStatus(order.getStatus());
        orderFind.setClient(order.getClient());

        Order update = orderRepository.save(orderFind);
        return update;
    }

    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Order orderFind = orderRepository.findById(id).orElse(null);
        orderRepository.deleteById(orderFind.getId());
    }

    @Override
    public Order findById(long id) {
        Order orderFind = orderRepository.findById(id).orElse(null);
        return orderFind;
    }
}
