package com.example.Springboot311.service;


import com.example.Springboot311.dao.UserDao;
import com.example.Springboot311.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



import java.util.List;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    @Transactional
    public User saveUser(User user) {
        return userDao.saveUser(user);
    }

    @Override
    @Transactional
    public void deleteUser(long id) {
        User user = getUser(id);
        userDao.deleteUser(user);
    }

    @Override
    public User getUser(long id) {
        return userDao.getUser(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("User with id " + id + " not found"));
    }

    @Override
    @Transactional
    public User updateUser(long id, User user) {
        User existingUser = getUser(id);
        existingUser.setName(user.getName());
        existingUser.setLastName(user.getLastName());
        existingUser.setAge(user.getAge());
        return userDao.updateUser(existingUser);
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

}
