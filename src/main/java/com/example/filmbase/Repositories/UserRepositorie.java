package com.example.filmbase.Repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.filmbase.Entitys.User;

@Repository 
public interface UserRepositorie extends JpaRepository<User, Integer> {
    User findByLogin(String login);
    
    User findByEmail(String email);

    List<User> findByShowforaddfr(boolean showforaddfr);

    List<User> findByLoginContainingAndShowforaddrfr(String login, boolean showforaddfr);
}
