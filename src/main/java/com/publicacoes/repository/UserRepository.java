package com.publicacoes.repository;

import com.publicacoes.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    @Autowired
    private UserData userData;

    public List<User> findAll() {
        return userData.getUsers();
    }

    public Optional<User> findById(Long id) {
        return userData.getUsers().stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(userData.getSequence().getAndIncrement());
            userData.getUsers().add(user);
        } else {
            userData.getUsers().removeIf(u -> u.getId().equals(user.getId()));
            userData.getUsers().add(user);
        }
        return user;
    }

    public void delete(User user) {
        userData.getUsers().removeIf(u -> u.getId().equals(user.getId()));
    }
}
