package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase de un arma
 * @author odeleondev
 * @version 1.0.0
 */
public class Arma {
    private final String identificador;
    private final int danio;
    private int durabilidad;

    /**
     * Constructor por defecto del arma.
     */
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.durabilidad = 3;
    }

    /**
     * Constructor de la clase con identificador
     * @param identificador String valor unico del arma
     */
    public Arma(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.danio = 20;
        this.durabilidad = 3;
    }

    /**
     * Constructor con todas las caracteristicas
     * @param identificador String valor unico del arma
     * @param danio int daño del arma
     * @param durabilidad int durabilidad del arma
     */
    public Arma(String identificador, int danio, int durabilidad) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (danio < 1) {
            throw new IllegalArgumentException();
        }
        this.danio = danio;
        this.durabilidad = durabilidad;
    }

    /**
     * Identificador del arma
     * @return String
     */
    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Daño del arma
     * @return int
     */
    public int getDanio() {
        return this.danio;
    }

    /**
     * Durabilidad del arma
     * @return int
     */
    public int getDurabilidad() {
        return this.durabilidad;
    }

    /**
     * Función que realiza el arma al atacar
     * @return int
     */
    public int atacar() {
        if (durabilidad < 1) {
            return 0;
        }
        durabilidad = durabilidad - 1;
        return danio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Arma arma = (Arma) o;
        return Objects.equals(identificador, arma.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Arma{" +
                "identificador='" + identificador + '\'' +
                ", danio=" + danio +
                ", durabilidad=" + durabilidad +
                '}';
    }
}
