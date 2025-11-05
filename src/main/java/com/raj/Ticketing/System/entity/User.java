package com.raj.Ticketing.System.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.raj.Ticketing.System.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    private  String userName;

    @Column(nullable = false,unique = true)
    private  String email;

    private  String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "createdBy",cascade = CascadeType.ALL)
    private List<Ticket> ticketsCreated;

    @OneToMany(mappedBy = "assignedTo" ,cascade = CascadeType.ALL)
    private List<Ticket> ticketsAssigned;


    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Comment> comments;




}
