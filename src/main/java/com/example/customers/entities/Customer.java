package com.example.customers.entities;

import lombok.Data;//para evitar escribir codigo repetitivo

@Data  //anotacion de la libreria lombok que junta varias anotaciones en una sola: getters, setters, toString, HashCode, equals, constructores
public class Customer {
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private String address;
}