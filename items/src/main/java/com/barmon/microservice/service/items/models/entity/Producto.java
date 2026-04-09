package com.barmon.microservice.service.items.models.entity;

import java.util.Date;

public class Producto {

    private Long id;
    private String nombre;
    private double precio;
    private Date createProduct;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public Date getCreateProduct() {
        return createProduct;
    }

    public void setCreateProduct(Date createProduct) {
        this.createProduct = createProduct;
    }
}

