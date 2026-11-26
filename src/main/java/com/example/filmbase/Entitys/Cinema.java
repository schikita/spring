package com.example.filmbase.Entitys;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Entity 
public class Cinema {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @JsonIgnore 
    @OneToMany (mappedBy =  "cinemas")
    private Set<CinemaUser> cinemaUsers;

    private String urlImage;
    private String headname;
    private String director;
    private String zhanr;
    private String aboutis;
    private int year;
    private int marks;
    private float rating;
}
