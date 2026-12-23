package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase de un guerrero
 * @author odeleondev
 * @version 1.0.0
 */
public class Guerrero {
    private final String identificador;
    private String nombre;
    private final Arma arma;

    /**
     * Constructor por defecto del guerrero
     */
    public Guerrero() {
        this.identificador = UUID.randomUUID().toString();
        this.arma = new Arma();
        this.nombre = "Guerrero";
    }

    /**
     * Constructor de la clase con identificador
     * @param identificador String valor unico del guerrero
     */
    public Guerrero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.arma = new Arma();
        this.nombre = "Guerrero";
    }

    /**
     * Constructor con todas las caracteristicas del guerrero
     * @param identificador String valor unico del guerrero
     * @param nombre String nombre del guerrero
     * @param arma Arma del guerrero
     */
    public Guerrero(String identificador, String nombre, Arma arma) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        if (arma == null) {
            throw new NullPointerException();
        }
        this.identificador = identificador;
        this.arma = arma;
        this.nombre = nombre;
    }

    /**
     * Identificador del guerrero
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Nombre del guerrero
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Arma del guerrero
     * @return Arma
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Pogramasión defensiva para el nombre
     * @param nombre String nombre del guerrero
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    /**
     * Función que hace el guerrero al atacar con el arma
     * @return int
     */
    public int atacar() {
        return arma.atacar();
    }


    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Guerrero guerrero = (Guerrero) object;
        return Objects.equals(identificador, guerrero.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Guerrero{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", arma=" + arma +
                '}';
    }
}