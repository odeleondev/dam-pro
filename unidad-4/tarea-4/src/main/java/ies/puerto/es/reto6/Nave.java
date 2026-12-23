package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Nave {
    private final String identificacion;
    private final int vida;
    private final Arma arma;
    private final Escudo escudo;

    // TODO: Implementar y documentar.
    public Nave() {
        this.identificacion = UUID.randomUUID().toString();
        this.vida = 100;
        this.arma = new Arma();
        this.escudo = new Escudo();
    }

    // TODO: Implementar y documentar.
    public Nave(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificacion = identificador;
        this.vida = 100;
        this.arma = new Arma();
        this.escudo = new Escudo();
    }

    // TODO: Implementar y documentar.
    public Nave(String identificador, int vida, Arma arma, Escudo escudo) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificacion = identificador;
        this.vida = vida;
        this.arma = arma;
        this.escudo = escudo;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return this.identificacion;
    }

    // TODO: Implementar y documentar.
    public int getVida() {
        return this.vida;
    }

    // TODO: Implementar y documentar.
    public Arma getArma() {
        return this.arma;
    }

    // TODO: Implementar y documentar.
    public Escudo getEscudo() {
        return this.escudo;
    }

    // TODO: Implementar y documentar.
    public int disparar() {
        if (vida == 0) {
            return 0;
        }
        return arma.disparar();
    }

    // TODO: Implementar y documentar.
    public void recibirImpacto(int impacto) {
        escudo.absorber(impacto);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Nave nave = (Nave) o;
        return Objects.equals(identificacion, nave.identificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificacion);
    }

    @Override
    public String toString() {
        return "Nave{" +
                "identificacion='" + identificacion + '\'' +
                ", vida=" + vida +
                ", arma=" + arma +
                ", escudo=" + escudo +
                '}';
    }
}
