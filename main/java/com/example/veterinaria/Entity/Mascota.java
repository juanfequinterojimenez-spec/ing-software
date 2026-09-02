package com.example.veterinaria.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Entity
@Table(name="mascotas")
@Data
public class Mascota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "la especie es obligatorio")
    private String especie;

    @NotBlank(message = "la raza es obligatorio")
    private String raza;

    @NotBlank(message = "la edad es obligatoria")
    @Column(unique = true, nullable = false)
    private Integer edad;

    @NotBlank(message = "el peso es obligatorio")
    @Column(unique = true, nullable = false)
    private double peso;

    @ManyToMany
    @JoinTable(
            name = "mascota_veterinario",
            joinColumns = @JoinColumn(name = "mascota_id"),
            inverseJoinColumns = @JoinColumn(name = "veterinario_id")
    )
    private List<veterinario> veterinarios;

    @OneToOne(mappedBy = "mascota", cascade = CascadeType.ALL)
    private  Historiaclinica historia;

}
