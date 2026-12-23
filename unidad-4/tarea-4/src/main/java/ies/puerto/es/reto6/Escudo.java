package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Escudo {
    private final String identificacion;
    private int resistencia;

    // TODO: Implementar y documentar.
    public Escudo() {
        this.identificacion = UUID.randomUUID().toString();
        this.resistencia = 50;
    }

    // TODO: Implementar y documentar.
    public Escudo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificacion = identificador;
        this.resistencia = 50;
    }

    // TODO: Implementar y documentar.
    public Escudo(String identificador, int resistencia) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificacion = identificador;
        this.resistencia = resistencia;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificacion;
    }

    // TODO: Implementar y documentar.
    public int getResistencia() {
        return this.resistencia;
    }

    // TODO: Implementar y documentar.
    public int absorber(int impacto) {
        if (impacto < 0) {
            return 0;
        }
        resistencia = resistencia - impacto;
        return resistencia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Escudo escudo = (Escudo) o;
        return Objects.equals(identificacion, escudo.identificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificacion);
    }

    @Override
    public String toString() {
        return "Escudo{" +
                "identificacion='" + identificacion + '\'' +
                ", resistencia=" + resistencia +
                '}';
    }
}
