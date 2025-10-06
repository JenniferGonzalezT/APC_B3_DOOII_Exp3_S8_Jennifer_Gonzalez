package com.cinesmagenta.modelo;

public class Cartelera {
    // Atributos
    private Integer id;
    private String titulo;
    private String director;
    private Integer anio;
    private Integer duracion; // en minutos
    private Genero genero;

    // Constructores
    public Cartelera() {
    }

    public Cartelera(String titulo, String director, Integer anio, Integer duracion, Genero genero) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
    }

    public Cartelera(Integer id, String titulo, String director, Integer anio,
            Integer duracion, Genero genero) {
        this.id = id;
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
    }
    
    //Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
    
    @Override
    public String toString() {
        return titulo + " - " + director + " (" + anio + ")";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cartelera)) return false;
        Cartelera c = (Cartelera) o;
        return id != null && id.equals(c.getId());
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
