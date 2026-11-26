package com.example.filmbase.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.filmbase.Entitys.Cinema;
import com.example.filmbase.Entitys.CinemaUser;
import com.example.filmbase.Entitys.User;

@Repository 
public interface CinemaUserRepositorie extends JpaRepository<CinemaUser, Integer> {
    CinemaUser findByCinemasAndUser(Cinema cinema, User user);

    List<CinemaUser> findCinemaUserByCinemas_HeadnameContainingAndUsers(String headname, User user);

    List<CinemaUser> findAllByUsers(User user);
}
