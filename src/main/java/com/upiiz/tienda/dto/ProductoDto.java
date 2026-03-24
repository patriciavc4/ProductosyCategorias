package com.upiiz.tienda.dto;

public class ProductoDto {

    private Long idProducto;
    private String nombreProducto;
    private double precioProducto;

    private Long idCategoria;
    private String nombreCategoria;

    public ProductoDto() {}

    public ProductoDto(Long idProducto, String nombreProducto, double precioProducto,Long idCategoria, String nombreCategoria) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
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

    public Long getIdCategoria() {

        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {

        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {

        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {

        this.nombreCategoria = nombreCategoria;
    }
}