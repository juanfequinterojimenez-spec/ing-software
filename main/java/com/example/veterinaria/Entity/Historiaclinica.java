package com.example.veterinaria.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="historias clinicas")
@Data
public class Historiaclinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "la fecha de apertura es obligatoria")
    private LocalDate fechaApertura;
    @NotBlank(message = "los antecedentes son obligatorios")
    private String antecedentes;
    private String observaciones;

    @OneToOne
    @JoinColumn(name = "id_mascota", unique = true)
    private Mascota mascota;




}
