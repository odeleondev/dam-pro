package arcade.app;

import arcade.modelo.Arma;
import arcade.modelo.Nave;
import arcade.modelo.NaveBlindada;

public class MisionSaturno {
    public static void main(String[] args) {
        NaveBlindada titan = new NaveBlindada
                ("TITAN", 8, new Arma("MARTILLO", 5), 99);
        System.out.println("Velocidad de TITAN: "+titan.velocidad());
        titan.apagarPropulsor(3);
        System.out.println("Velocidad de TITAN actualizada: "+titan.velocidad());
        System.out.println(titan);
    }
}
