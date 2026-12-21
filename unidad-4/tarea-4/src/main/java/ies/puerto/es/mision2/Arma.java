package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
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

    // TODO: Implementar y documentar.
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

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public int getDanio() {
        return this.danio;
    }

    // TODO: Implementar y documentar.
    public int getDurabilidad() {
        return this.durabilidad;
    }

    // TODO: Implementar y documentar.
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
