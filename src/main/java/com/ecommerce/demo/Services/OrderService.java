package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.Order;

import java.util.List;

public interface OrderService {

    Order save(Order order);

    Order update(Order order, long id);

    List<Order> findAll();

    void delete(long id);

    Order findById(long id);
}
