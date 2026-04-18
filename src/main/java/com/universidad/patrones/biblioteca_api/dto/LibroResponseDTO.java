package com.universidad.patrones.biblioteca_api.dto;

public class LibroResponseDTO {

    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private Integer anioPublicacion;
    private String categoria;

    public LibroResponseDTO() {}

    public LibroResponseDTO(Long id, String titulo, String autor, String isbn, Integer anioPublicacion, String categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anioPublicacion = anioPublicacion;
        this.categoria = categoria;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public Integer getAnioPublicacion() { return anioPublicacion; }
    public String getCategoria() { return categoria; }
}