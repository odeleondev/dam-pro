package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Objeto {
    private final String identificacion;
    private String nombre;

    // TODO: Implementar y documentar.
    public Objeto() {
        this.identificacion = UUID.randomUUID().toString();
        this.nombre = "Gema";
    }

    // TODO: Implementar y documentar.
    public Objeto(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificacion = identificador;
        this.nombre = "Gema";
    }

    // TODO: Implementar y documentar.
    public Objeto(String identificador, String nombre) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificacion = identificador;
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificacion;
    }

    // TODO: Implementar y documentar.
    public String getNombre() {
        return this.nombre;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Objeto objeto = (Objeto) o;
        return Objects.equals(identificacion, objeto.identificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificacion);
    }

    @Override
    public String toString() {
        return "Objeto{" +
                "identificacion='" + identificacion + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
