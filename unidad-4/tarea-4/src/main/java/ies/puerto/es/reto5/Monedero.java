package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase del monedero
 * @author odeleondev
 * @version 1.0.0
 */
public class Monedero {
    private final String identificador;
    private final int saldo;

    /**
     * Constructor por defecto de la clase
     */
    public Monedero() {
        this.identificador = UUID.randomUUID().toString();
        this.saldo = 100;
    }

    /**
     * Constructor del monedero con identificador
     * @param identificador String valor unico del monedero
     */
    public Monedero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.saldo = 100;
    }

    /**
     * Constructor del monedero con las caracteristicas
     * @param identificador String valor unico del monedero
     * @param saldo int saldo en el monedero
     */
    public Monedero(String identificador, int saldo) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.saldo = saldo;
    }

    /**
     * Identificador del monedero
     * @return String
     */
    public String getIdentificador() {
        return this.identificador;
    }

    /**
     * Saldo del monedero
     * @return int
     */
    public int getSaldo() {
        return this.saldo;
    }

    /**
     * Funcion que se realiza cuando se gasta el saldo
     * @param cantidad int cantidad del gasto
     * @return int
     */
    public boolean gastar(int cantidad) {
        if (cantidad < 0 || cantidad > 100) {
            return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Monedero monedero = (Monedero) o;
        return Objects.equals(identificador, monedero.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Monedero{" +
                "identificador='" + identificador + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
