package com.daw.cooperativa.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//UN CLIENTE SOLO PUEDE TENER UNA DIRECCION
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "direcciones")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String ciudad;

    @Column(nullable = false, length = 100)
    private String calle;

    @Column(nullable = false, length = 4)
    private String numero;

    @Column(length = 3)
    private String piso;

    @Column( length = 3)
    private String puerta;

    private int cp;

    private String pais;



}
