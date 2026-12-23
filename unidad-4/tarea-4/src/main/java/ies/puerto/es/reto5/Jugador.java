package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Jugador {
    private final String identificador;
    private  String nombre;
    private final Monedero monedero;


    // TODO: Implementar y documentar.
    public Jugador() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Jugador";
        this.monedero = new Monedero();
    }

    // TODO: Implementar y documentar.
    public Jugador(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Jugador";
        this.monedero = new Monedero();
    }

    // TODO: Implementar y documentar.
    public Jugador(String identificador, String nombre, Monedero monedero) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        this.monedero = monedero;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public String getNombre() {
        return this.nombre;
    }

    // TODO: Implementar y documentar.
    public Monedero getMonedero() {
        return this.monedero;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    // TODO: Implementar y documentar.
    public boolean comprar(Producto producto) {
        return producto != null;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Jugador jugador = (Jugador) o;
        return Objects.equals(identificador, jugador.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", monedero=" + monedero +
                '}';
    }
}
