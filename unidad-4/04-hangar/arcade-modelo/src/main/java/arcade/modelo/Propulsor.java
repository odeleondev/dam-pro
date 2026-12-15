 package arcade.modelo;

/**
 * Clase propulsor de la nave
 * @author odeleondev
 * @version 1.0.0
 */
public class Propulsor {
    private final static int VELOCIDAD_MAXIMA = 1500;
    private final static int VELOCIDAD_MINIMA = 0;
    int velocidad;

    /**
     * Constructor por defecto
     */
    public Propulsor(){
        this.velocidad = VELOCIDAD_MINIMA;
    }

    /**
     * Constructor con parametros de la clase
     * @param iVelocidad int Velocidad del propulsor
     */

    public Propulsor(int iVelocidad){
        setVelocidad(iVelocidad);
    }


    public int getVelocidad() {
        return velocidad;
    }



    public void setVelocidad(int iVelocidad) {
        if (iVelocidad > VELOCIDAD_MAXIMA) {
            throw new IllegalStateException("El propulsor supera la velocidad maxima");
        }
        if (iVelocidad < VELOCIDAD_MINIMA) {
            throw new IllegalStateException("El propulsor supera la velocidad maxima");
        }
        this.velocidad = iVelocidad;
    }
}