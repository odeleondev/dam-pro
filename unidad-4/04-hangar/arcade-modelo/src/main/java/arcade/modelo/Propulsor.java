package arcade.modelo;

/**
 * Clase propulsor de la nave
 * @author odeleondev
 * @version 1.0.0
 */
public class Propulsor {
    private final static int VELOCIDAD_MAXIMA = 1500;
    int velocidad;

    /**
     * Constructor por defecto
     */
    public Propulsor(){
        this.velocidad = 0;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
}




