package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase del producto
 * @author odeleondev
 * @version 1.0.0
 */
public class Producto {
    private final String identificador;
    private String nombre;
    private final int precio;

    /**
     * Construtor por defecto del producto
     */
    public Producto() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Poción";
        this.precio = 30;
    }

    /**
     * Constructor del producto con identificador
     * @param identificador String valor unico del producto
     */
    public Producto(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Poción";
        this.precio = 30;
    }

    /**
     * Constructor de la clase con todas las caracteristicas
     * @param identificador String valor unico del producto
     * @param nombre String nombre del producto
     * @param precio int precio del producto
     */
    public Producto(String identificador, String nombre, int precio) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    /**
     * Identificador del producto
     * @return String
     */
    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Nombre del producto
     * @return String
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * Precio del producto
     * @return int
     */
    public int getPrecio() {
        return this.precio;
    }

    /**
     * Programación defensiva del nombre
     * @param nombre String nombre del producto
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(identificador, producto.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}
