package com.upiiz.tienda.dto;

public class CategoriaDto {

    private Long idCategoria;
    private String nombreCategoria;
    private String descripcionCategoria;

    public CategoriaDto() {}

    public CategoriaDto(Long idCategoria, String nombreCategoria, String descripcionCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcionCategoria = descripcionCategoria;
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

    public String getDescripcionCategoria() {

        return descripcionCategoria;
    }

    public void setDescripcionCategoria(String descripcionCategoria) {
        this.descripcionCategoria = descripcionCategoria;
    }
}