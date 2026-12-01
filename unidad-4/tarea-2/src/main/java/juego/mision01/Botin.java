package juego.mision01;

/**
 * @author odeleondev
 * @version 1.0.0
 */
public final class Botin {
    private Botin() {
    }

    /**
     * Funcion que realiza la suma del botin de elite
     * @param valoresBotin int array de los valores del botin
     * @param umbralRareza int umbral de rareza
     * @return long con la suma de los valores
     * @throws IllegalArgumentException
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null) {
            throw new IllegalArgumentException();
        }
        if (valoresBotin.length == 0) {
            return 0;
        }
        long suma = 0L;
        for (int valores:valoresBotin) {
            if (valores >  umbralRareza) {
                suma = suma + valores;
            }
            return 0;
        }
        throw new UnsupportedOperationException("Misión pendiente");
    }
}
