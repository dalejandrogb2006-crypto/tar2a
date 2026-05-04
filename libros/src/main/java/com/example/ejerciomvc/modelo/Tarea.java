package com.example.ejerciomvc.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tareas") // Recomendado: especifica el nombre de la tabla en la BD
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Puedes agregar @Column(nullable = false) si quieres que la descripción sea obligatoria
    private String descripcion;

    /**
     * Constructor vacío: Es un requisito fundamental de JPA para poder
     * instanciar el objeto cuando recupera datos de la base de datos.
     */
    public Tarea() {
    }

    /**
     * Constructor con parámetros: Útil para crear tareas rápidamente
     * desde el Controlador o un Service.
     */
    public Tarea(String descripcion) {
        this.descripcion = descripcion;
    }

    // --- Getters y Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}