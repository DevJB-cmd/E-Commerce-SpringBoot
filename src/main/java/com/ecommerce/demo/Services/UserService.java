package com.ecommerce.demo.Services;

import com.ecommerce.demo.entity.User;

import java.util.List;

public interface UserService {

    User save(User user);

    User update(User user, long id);

    List<User> findAll();

    void delete(long id);

    User findById(long id);
}
