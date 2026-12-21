package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Cerradura {
    private final String identificador;
    private final String codigo;
    private boolean abierta;

    // TODO: Implementar y documentar.
    public Cerradura() {
        this.identificador = UUID.randomUUID().toString();
        this.codigo = "0000";
        this.abierta = false;
    }

    // TODO: Implementar y documentar.
    public Cerradura(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.codigo = "0000";
        this.abierta = false;
    }

    // TODO: Implementar y documentar.
    public Cerradura(String identificador, String codigo, boolean abierta) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.codigo = codigo;
        this.abierta = abierta;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificador;
    }

    // TODO: Implementar y documentar.
    public String getCodigo() {
        return this.codigo;
    }

    // TODO: Implementar y documentar.
    public boolean getAbierta() {
        return this.abierta;
    }

    // TODO: Implementar y documentar.
    public boolean intentarAbrir(String intento) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public void cerrar() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cerradura cerradura = (Cerradura) o;
        return Objects.equals(identificador, cerradura.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Cerradura{" +
                "identificador='" + identificador + '\'' +
                ", codigo='" + codigo + '\'' +
                ", abierta=" + abierta +
                '}';
    }
}
