package com.rest_api.REST_API_Tutorial.Entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "Login")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Email")
    private String email;

    @Column(name = "Password")
    private String password;
}