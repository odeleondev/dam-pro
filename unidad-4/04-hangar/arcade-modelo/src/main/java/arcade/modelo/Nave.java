package arcade.modelo;

import java.util.Objects;

/**
 * Nave del jugador en ASTRO PIXEL.
 * @author odeleondev
 * @version 1.0.0
 */
public class Nave {

    public static final int MAX_VIDAS = 9;
    //MAYUSCULAS_MAYUSCULA
    private String nombre;
    private int vidas;
    private Arma arma;
    private Propulsor[] propulsores;

    /**
     * Crea una nave.
     *
     * @param nombre nombre de la nave; no puede quedar en blanco
     * @param iVidas vidas iniciales, entre 1 y MAX_VIDAS
     * @param arma arma inicial; no puede ser null
     * @throws IllegalArgumentException si el nombre o las vidas no son validos
     * @throws NullPointerException si el arma es null
     */
    public Nave(String nombre, int iVidas, Arma arma) {
        vidas = validarVidas(iVidas);
        this.nombre = validarNombre(nombre);
        if (arma == null) {
            throw new NullPointerException("La nave no puede ser null");
        }
        this.arma = arma;
        propulsores = new Propulsor[4];
        propulsores[0] = new Propulsor(500);
        propulsores[1] = new Propulsor(1000);
        propulsores[2] = new Propulsor(2);
        propulsores[3] = new Propulsor(200);
    }

    /**
     * Comprueba un número de vidas sin necesitar ninguna nave (método estático).
     *
     * @param iVidas número de vidas que se quiere comprobar
     * @return true si está entre 1 y MAX_VIDAS, ambos incluidos
     */
    public static boolean vidasValidas(int iVidas) {
        if (iVidas < 1 || iVidas > MAX_VIDAS) {
            return false;
        }
        return true;
    }

    /**
     * Devuelve el nombre de la nave.
     *
     * @return el nombre de la nave
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la nave.
     *
     * @param sNombre String nuevo nombre; no puede ser null ni quedar en blanco
     * @throws IllegalArgumentException si el nombre está en blanco
     */
    public void setNombre(String sNombre) {
        this.nombre = validarNombre(sNombre);
    }

    private static String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("el nombre no puede quedar en blanco");
        }
        return nombre.trim();
    }

    private static int validarVidas(int iVidas) {
        if (iVidas < 1 || iVidas > MAX_VIDAS) {
            throw new IllegalArgumentException("El numero de vidas es erroneo");
        }
        return iVidas;
    }

    /**
     * Devuelve las vidas que le quedan.
     *
     * @return las vidas que le quedan
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Setter que modidica las vidas de la nave
     *
     * @param iVidas
     */
    public void setVidas(int iVidas) {
        if (iVidas < 1 || iVidas > MAX_VIDAS) {
            throw new IllegalArgumentException("El numero de vidas es erroneo");
        }
        this.vidas = iVidas;
    }

    /**
     * Devuelve el arma actual.
     *
     * @return el arma actual
     */
    public Arma getArma() {
        return arma;
    }

    /**
     * Resta una vida. Las vidas nunca bajan de 0.
     * Funcion que resta una vida. Las vidas siempre serán >= 0.
     */
    public void recibirImpacto() {
        if (vidas < 1) {
            return;
        }
        vidas--;
    }

    /**
     * Devuelve true cuando a la nave no le quedan vidas.
     *
     * @return true cuando a la nave no le quedan vidas
     */
    public boolean isDestruida() {
/**
 if(vidas == 0) {
 return true;
 }
 return false;
 **/
        return vidas == 0;
    }

    /**
     * Dispara con el arma actual.
     *
     * @return el texto del disparo, por ejemplo "Rayo dispara: LASER (10 de impacto)"
     * @throws IllegalStateException si la nave está destruida
     */
    public String disparar() {

        if(isDestruida()){
            throw new IllegalStateException("Una nave destruida no puede disparar");
        }
        return getNombre() + " dispara: " + arma;
    }

    /**
     * Sustituye el arma actual.
     *
     * @param nueva arma nueva; no puede ser null
     * @throws NullPointerException si el arma es null
     */
    public void cambiarArma(Arma nueva) {
        this.arma = Objects.requireNonNull(nueva, "la nave necesita un arma");
    }

    /**
     * Devuelve nombre, vidas y arma, por ejemplo "Rayo | vidas: 3 | arma: LASER (10 de impacto)".
     *
     * @return nombre, vidas y arma, por ejemplo "Rayo | vidas: 3 | arma: LASER (10 de impacto)"
     */
    @Override
    public String toString() {
        return nombre + " vidas: " + vidas + " | ARMA: " + arma;
    }

    /**
     * Dos naves son iguales si tienen el mismo nombre.
     *
     * @param otro objeto con el que se compara
     * @return true si es una nave con el mismo nombre
     */
    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (!(otro instanceof Nave nave)) {
            return false;
        }
        return nombre.equals(nave.nombre);
    }

    /**
     * Función que calcula la velocidad de la nave.
     * @return int con la velocidad actual de la nave.
     */
    public int velocidad() {
        int resultado = 0;
        for (Propulsor propulsor:propulsores) {
            resultado = resultado + propulsor.getVelocidad();
        }
        return resultado;
    }

    /**
     * Función que apaga un proplsor de la nave.
     * @param inumeroPropulsor int que indica el propulsor que deseamos apagar
     * @return boolen tru/false si ha sido posible apagar
     */
    public boolean apagarPropulsor(int inumeroPropulsor) {
        if (inumeroPropulsor < 0 || inumeroPropulsor >= propulsores.length) {
            throw new IllegalStateException("El propulsor indicado es incorrecto.");
        }
        propulsores[inumeroPropulsor].setVelocidad(0);
        return true;
    }
}
