package com.barmon.microservice.service.items.models.entity;

public class Items {

    private Long id;
    private Producto producto;
    private Integer cantidad;


    public Items() {
    }

    public Items(Long id, Producto producto, Integer cantidad) {
        this.id = id;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getTotal(){
        return cantidad.doubleValue() * producto.getPrecio();
    }

}
