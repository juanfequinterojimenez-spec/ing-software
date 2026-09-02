package com.example.veterinaria.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="propietarios")
@Data
public class Propietarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "el documento es obligatorio")
    private String documento;
    @Email(message = "email no valido")
    private String correo;

    @OneToMany(mappedBy = "propietario")
    private List<Mascota> mascotas;



}
