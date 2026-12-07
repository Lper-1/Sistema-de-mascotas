
package com.mascotaspoo;

public class Pajaro extends ANIMAL {

    public Pajaro(String nombre, int edad, double peso) {

        super(nombre, edad, peso);
    }

    @Override
    public void hacerSonido() {

        System.out.println(
                getNombre() + " dice: ¡Pío pío!");
    }

    @Override
    public void dormir() {

        System.out.println(
                getNombre() + " duerme en su nido...");
    }
}
