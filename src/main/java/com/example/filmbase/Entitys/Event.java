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
@Table(name = "events")
public class Event {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String place;
    private String eventDate;
    private String description;

    @ManyToOne 
    @JoinColumn (name = "cinema_id")
    private Cinema cinema;

    @ManyToOne 
    @JoinColumn (name = "user_id")
    private User user;
}
