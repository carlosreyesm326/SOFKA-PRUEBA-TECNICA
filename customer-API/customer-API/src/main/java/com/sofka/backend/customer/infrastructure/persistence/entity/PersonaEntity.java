package com.sofka.backend.customer.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Persona")
@Entity

public class PersonaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String nombre;

    @Column(length = 50)
    private String genero;

    private Integer edad;

    @Column(unique = true, nullable = false, length = 50)
    private String identificacion;

    @Column(columnDefinition = "TEXT")
    private String direccion;

    @Column(length = 20)
    private String telefono;

    @OneToOne(mappedBy = "personaEntity")
    private ClienteEntity clienteEntity;


}
