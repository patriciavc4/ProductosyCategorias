package com.upiiz.tienda.models;

public class Producto {

    private Long idProducto;
    private String nombreProducto;
    private double precioProducto;
    private Categoria categoria;

    public Producto() {}

    public Producto(Long idProducto, String nombreProducto, double precioProducto, Categoria categoria) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.categoria = categoria;
    }

    public Long getIdProducto() {

        return idProducto;
    }

    public void setIdProducto(Long idProducto) {

        this.idProducto = idProducto;
    }

    public String getNombreProducto() {

        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {

        this.nombreProducto = nombreProducto;
    }

    public double getPrecioProducto() {

        return precioProducto;
    }

    public void setPrecioProducto(double precioProducto) {

        this.precioProducto = precioProducto;
    }

    public Categoria getCategoria() {

        return categoria;
    }

    public void setCategoria(Categoria categoria) {

        this.categoria = categoria;
    }
}