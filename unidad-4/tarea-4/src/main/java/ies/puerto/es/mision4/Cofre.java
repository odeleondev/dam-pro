package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Cofre {
    private final String identificador;
    private final Cerradura cerradura;
    private int tesoro;

    // TODO: Implementar y documentar.
    public Cofre() {
        this.identificador = UUID.randomUUID().toString();
        this.cerradura = new Cerradura();
        this.tesoro = 50;
    }

    // TODO: Implementar y documentar.
    public Cofre(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.cerradura = new Cerradura();
        this.tesoro = 50;
    }

    // TODO: Implementar y documentar.
    public Cofre(String identificador, Cerradura cerradura, int tesoro) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.cerradura = cerradura;
        this.tesoro = tesoro;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public Cerradura getCerradura() {
        return this.cerradura;
    }

    // TODO: Implementar y documentar.
    public int getTesoro() {
        return this.tesoro;
    }

    // TODO: Implementar y documentar.
    public boolean abrir(String intento) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public int recoger() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cofre cofre = (Cofre) o;
        return Objects.equals(identificador, cofre.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Cofre{" +
                "identificador='" + identificador + '\'' +
                ", cerradura=" + cerradura +
                ", tesoro=" + tesoro +
                '}';
    }
}
