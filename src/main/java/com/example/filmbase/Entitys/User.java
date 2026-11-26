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
@Table(name = "users")
public class User {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String login;
    private String email;
    private String password;
    private boolean showforaddfr;
    private boolean showtherfilms;

    @JsonIgnore 
    @OneToMany(mappedBy = "users")
    private Set<CinemaUser> cinemaUsers;

    @JsonIgnore 
    @OneToMany (mappedBy = "usersone")
    private Set<FriendRelationship> friendsFromMe;

    @JsonIgnore 
    @OneToMany (mappedBy = "userstwo")
    private Set<FriendRelationship> friendsFromMe;

}
