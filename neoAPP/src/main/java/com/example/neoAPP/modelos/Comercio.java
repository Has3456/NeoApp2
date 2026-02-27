package com.example.neoAPP.modelos;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
@Table(name = "comercio")

public class Comercio {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer id;
    private String nit;
    private String nombre;
    private String actividad;
    private String contacto;

    private String telefono;
    private String direccion;
    private String representanteLegal;
    private LocalDate fechaRegistro;
    private Boolean estado;

    // Constructor vacío
    public Comercio() {
    }

    // Constructor con todos los campos
    public Comercio(Integer id, String nit, String nombre, String actividad, String contacto,
                    String telefono, String direccion, String representanteLegal, LocalDate fechaRegistro, Boolean estado) {
        this.id = id;
        this.nit = nit;
        this.nombre = nombre;
        this.actividad = actividad;
        this.contacto = contacto;
        this.telefono = telefono;
        this.direccion = direccion;
        this.representanteLegal = representanteLegal;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    




}
