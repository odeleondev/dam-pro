package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Arma {
    private final String identificador;
    private final int danio;
    private int municion;

    // TODO: Implementar y documentar.
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.municion = 5;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.danio = 20;
        this.municion = 5;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador, int danio, int municion) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.danio = danio;
        this.municion = municion;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public int getDanio() {
        return this.danio;
    }

    // TODO: Implementar y documentar.
    public int getMunicion() {
        return this.municion;
    }

    // TODO: Implementar y documentar.
    public int disparar() {
        if (municion < 1) {
            return 0;
        }
        municion = municion - 1;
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
                ", municion=" + municion +
                '}';
    }
}
