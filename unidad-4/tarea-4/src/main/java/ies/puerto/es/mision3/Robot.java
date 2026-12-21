package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Robot {
    private final String identificador;
    private String nombre;
    private int sector;
    private final Bateria bateria;

    // TODO: Implementar y documentar.
    public Robot() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Robot";
        this.sector = 0;
        this.bateria = new Bateria();
    }

    // TODO: Implementar y documentar.
    public Robot(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Robot";
        this.sector = 0;
        this.bateria = new Bateria();
    }

    // TODO: Implementar y documentar.
    public Robot(String identificador, String nombre, int sector, Bateria bateria) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = nombre;
        this.sector = sector;
        this.bateria = bateria;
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
    public int getSector() {
        return this.sector;
    }

    // TODO: Implementar y documentar.
    public Bateria getBateria() {
        return this.bateria;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // TODO: Implementar y documentar.
    public boolean mover() {
        if (Integer.MAX_VALUE < 1) {
            return false;
        }
        this.bateria.consumir(1);
        this.sector = this.sector +1;
        return true;
    }

    // TODO: Implementar y documentar.
    public void recargar(int cantidad) {
        bateria.recargar(cantidad);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Robot robot = (Robot) o;
        return Objects.equals(identificador, robot.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Robot{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", sector=" + sector +
                ", bateria=" + bateria +
                '}';
    }
}
