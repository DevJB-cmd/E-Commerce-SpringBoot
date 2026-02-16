package com.ecommerce.demo.ServicesImp;

import com.ecommerce.demo.Services.UserService;
import com.ecommerce.demo.entity.User;
import com.ecommerce.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;

    public UserServiceImp(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user) {
        User saved = userRepository.save(user);
        return saved;
    }

    @Override
    public User update(User user, long id) {
        User userFind = userRepository.findById(id).orElse(null);
        userFind.setFirstName(user.getFirstName());
        userFind.setLastName(user.getLastName());
        userFind.setPhone(user.getPhone());
        userFind.setEmail(user.getEmail());
        userFind.setUsername(user.getUsername());
        userFind.setPassword(user.getPassword());

        User update = userRepository.save(userFind);
        return update;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public void delete(long id) {
        User userFind = userRepository.findById(id).orElse(null);
        userRepository.deleteById(userFind.getId());
    }

    @Override
    public User findById(long id) {
        User userFind = userRepository.findById(id).orElse(null);
        return userFind;
    }
}
