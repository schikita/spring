package com.example.filmbase.Entitys;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
public class FriendRelationship {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne 
    @JoinColumn (name = "usersone_id")
    private User usersone;

    @ManyToOne 
    @JoinColumn (name = "usertwo_id")
    private User userstwo;
}
