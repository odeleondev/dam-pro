package arcade.modelo;

import com.sun.jdi.ThreadReference;

public class NaveBlindada extends Nave{
    public static final int BLINDAJE_MAXIMO = 100;
    public static final int BLINDAJE_MINIMO = 1;
    private int blindaje;


    /**
     * Crea una nave blindada.
     *
     * @param sNombre String nombre de la nave; no puede quedar en blanco
     * @param iVidas int vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma   Arma inicial; no puede ser null
     * @throws IllegalArgumentException si el nombre o las vidas no son validos
     * @throws NullPointerException     si el arma es null
     */
    public NaveBlindada(String sNombre, int iVidas, Arma arma) {
        super(sNombre, iVidas, arma);
        this.blindaje = BLINDAJE_MAXIMO;
    }

    /**
     * Crea una nave blindada.
     *
     * @param sNombre String nombre de la nave; no puede quedar en blanco
     * @param iVidas int vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma   Arma inicial; no puede ser null
     * @param iBlindaje
     * @throws IllegalArgumentException si el nombre o las vidas no son validos
     * @throws NullPointerException     si el arma es null
     */
    public NaveBlindada(String sNombre, int iVidas, Arma arma, int iBlindaje) {
        super(sNombre, iVidas, arma);
        setBlindaje(iBlindaje);
    }

    public int getBlindaje() {
        return blindaje;
    }

    public void setBlindaje(int iBlindaje) {
        if (iBlindaje < BLINDAJE_MINIMO || iBlindaje > BLINDAJE_MAXIMO){
            throw new IllegalStateException("El blindaje es incorrecto");
        }
        this.blindaje = iBlindaje;
    }

    @Override
    public String toString() {
        return blindaje.iBlindaje;
    }
}
