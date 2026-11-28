package com.wanderlog.api.Services;


import com.wanderlog.api.Domain.User;

import java.util.List;

public interface UserService {
    List<User> retrieveAllUsers();
    User retrieveUser(Long userId);
    User addUser(User user);
    void removeUser(Long userId);
    User modifyUser(User user);
}
