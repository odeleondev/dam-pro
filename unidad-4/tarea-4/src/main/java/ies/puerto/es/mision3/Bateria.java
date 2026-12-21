package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Bateria {
    private final String identificador;
    private final int capacidad;
    private int energia;

    // TODO: Implementar y documentar.
    public Bateria() {
        this.identificador = UUID.randomUUID().toString();
        this.capacidad = 10;
        this.energia = 10;
    }

    // TODO: Implementar y documentar.
    public Bateria(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.capacidad = 10;
        this.energia = 10;
    }

    // TODO: Implementar y documentar.
    public Bateria(String identificador, int capacidad, int energia) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.capacidad = capacidad;
        this.energia = energia;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public int getCapacidad() {
        return this.capacidad;
    }

    // TODO: Implementar y documentar.
    public int getEnergia() {
        return this.energia;
    }

    // TODO: Implementar y documentar.
    public boolean consumir(int cantidad) {
        if (cantidad < 0) {
            return true;
        }
        return false;
    }

    // TODO: Implementar y documentar.
    public void recargar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        energia = energia + cantidad;
        if (energia > capacidad) {
            energia = capacidad;
        }
        return;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bateria bateria = (Bateria) o;
        return Objects.equals(identificador, bateria.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Bateria{" +
                "identificador='" + identificador + '\'' +
                ", capacidad=" + capacidad +
                ", energia=" + energia +
                '}';
    }
}

