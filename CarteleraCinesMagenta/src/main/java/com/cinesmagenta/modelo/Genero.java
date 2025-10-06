package com.cinesmagenta.modelo;

/**
 * Enumeración que define los géneros disponibles para las películas
 */

public enum Genero {
    COMEDIA("Comedia"),
    DRAMA("Drama"),
    ACCION("Acción"),
    TERROR("Terror"),
    CIENCIA_FICCION("Ciencia Ficción"),
    ROMANCE("Romance"),
    AVENTURA("Aventura"),
    SUSPENSO("Suspenso");

    private final String nombre;

    Genero(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

    /**
     * Obtiene el enum a partir del nombre del género
     * 
     * @param nombre el nombre del género
     * @return el enum correspondiente
     */
    public static Genero fromString(String nombre) {
        for (Genero genero : Genero.values()) {
            if (genero.nombre.equalsIgnoreCase(nombre)) {
                return genero;
            }
        }
        throw new IllegalArgumentException("Género no válido: " + nombre);
    }
}
