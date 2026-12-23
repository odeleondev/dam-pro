package ies.puerto.es.reto7;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Inventario {
    private final String identificador;
    private final Objeto[] elementos;

    // TODO: Implementar y documentar.
    public Inventario() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Objeto[3];
    }

    // TODO: Implementar y documentar.
    public Inventario(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Objeto[3];
    }

    // TODO: Implementar y documentar.
    public Inventario(String identificador, Objeto[] elementos) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = elementos;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public Objeto[] getElementos() {
        return this.elementos;
    }

    // TODO: Implementar y documentar.
    public boolean agregar(Objeto objeto) {
        if (objeto == null) {
         return false;
        }
        if (!identificador.isEmpty() ||) {
            return false;
        }
        return true;
    }

    // TODO: Implementar y documentar.
    public Objeto buscar(String identificador) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public boolean eliminar(String identificador) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public int contar() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Inventario that = (Inventario) o;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Inventario{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
