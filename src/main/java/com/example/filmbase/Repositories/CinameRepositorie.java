package com.example.filmbase.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.filmbase.Entitys.Cinema;

@Repository 
public interface CinameRepositorie extends JpaRepository<Cinema, Integer> {
    List<Cinema> findByHeadNameContainingOrZhanrContainingOrDirectorContaining(String headname, String zhanr, String director);

    List<Cinema> findByHeadnameAndYear(String headname, int year);
}
