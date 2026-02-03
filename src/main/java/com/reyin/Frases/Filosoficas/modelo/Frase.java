package com.reyin.Frases.Filosoficas.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter @Setter
public class Frase {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, length=10000)
    private String texto;

    private String autor;
    private String fuente;
    private Integer impacto;
    private String categorias;
    private LocalDate fechaCreacion;
    private LocalDate ultimaLectura;
    private Integer vistas;

    @Column(length = 1000)
    private String notasPersonales;

    private boolean favorita;

    public Frase() {}
}
