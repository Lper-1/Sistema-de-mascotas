
package com.mascotaspoo;

public class Hamster extends ANIMAL {

    // Atributo propio
    private double pesoAlmacenado;

    // Constructor
    public Hamster(String nombre, int edad, double peso, double pesoAlmacenado) {

        super(nombre, edad, peso);

        setPesoAlmacenado(pesoAlmacenado);
    }

    // Getter
    public double getPesoAlmacenado() {
        return pesoAlmacenado;
    }

    // Setter con validación
    public void setPesoAlmacenado(double pesoAlmacenado) {

        if (pesoAlmacenado >= 0) {

            this.pesoAlmacenado = pesoAlmacenado;

        } else {

            System.out.println(
                    "Error: el peso almacenado no puede ser negativo. Se asigna 0.0.");

            /*
             * Decisión tomada:
             * Si se introduce un valor negativo,
             * se establece el valor 0.0,
             */
            this.pesoAlmacenado = 0.0;
        }
    }

    // Implementación del método abstracto
    @Override
    public void hacerSonido() {

        System.out.println(
                getNombre() + " dice: ¡Squeak squeak!");
    }

    // Método exclusivo
    public void correrEnRueda() {

        System.out.println(
                getNombre() + " está corriendo en su rueda.");
    }

    // Método exclusivo
    public void almacenarComida(double gramos) {

        if (gramos > 0) {

            pesoAlmacenado += gramos;

            System.out.println(getNombre() + " ha almacenado "+ gramos + " gramos de comida.");

        } else {

            System.out.println("Error: la cantidad debe ser mayor que 0.");
        }
    }

    // Método exclusivo
    public void vaciarMejillas() {

        pesoAlmacenado = 0.0;

        System.out.println(getNombre() + " se ha comido toda la comida almacenada.");
    }

    // Sobrescritura de dormir
    @Override
    public void dormir() {

        System.out.println(getNombre() + " duerme de día... ¡pero por la noche no para!");
    }
}