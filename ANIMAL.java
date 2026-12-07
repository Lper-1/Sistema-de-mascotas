package com.mascotaspoo;

import java.util.ArrayList;
import java.util.List;

public abstract class ANIMAL {
    
    //ENCAPSULAMIENTO
    // Atributos privados solo accesibles dentro de la clase
    // El resto del programa debe usar metodos getter y setter
    private String nombre;
    private int edad;
    private double peso;

    public ANIMAL (String nombre, int edad, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    //Geters
    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }

    public int getEdad() {
        return edad;
    }
    //Stters con validación (protegen el estado del objeto)
    public void setNombre (String nombre) {
        if (nombre != null && !nombre.isEmpty()) this.nombre = nombre;
    }

    public void setEdad (int edad) {
        if (edad >= 0) this.edad = edad;
    }

    public void setPeso(double peso) {
    if (peso >= 0) {
        this.peso = peso;
    }
}

    //ABSTRACCIÓN
    //Metodo sin cuerpo ya que cada subclase lo va a tener que implementar
    //No sabemos como suena un animal genérico pero se que hace ruido

    public abstract void hacerSonido();

    //Metodo concreto que las subclases van ha heredar sin reescribir

    public void dormir(){
        System.out.println(nombre + " esta durmiendo...zzz");
    }

    public static void main(String[] args) {
        //POLIMORISMO (referencias)
        //Variables de tipo Animal va a apuntar a los objetos Perro/Gato/Pajaro

        List<ANIMAL> animales = new ArrayList<>();

        animales.add(new Perro("Rocky", 3));
        animales.add(new Gato("Michi", 2));
        animales.add(new Pajaro("Piolin", 1));
        animales.add(new Pez("Nemo", 1, 0.2, "salada"));
        animales.add(new Hamster("Boli", 1, 0.15, 10.0));


        for (ANIMAL a: animales) {
        System.out.println("---POLIMORFISMO EN ACCION---");
        System.out.println("---" + a.getNombre() + "---");
        a.hacerSonido(); //Se decide en ejecución según en objeto real
        a.dormir(); //Se hereda directamente

        System.out.println();
        }
        
        //ENCAPSULAMIENTO (setter con validación)

        System.out.println("---ENCAPSULAMIENTO EN ACCIÓN---");
        ANIMAL primero = animales.get(0);
        System.out.println("Edad actual de " + primero .getNombre() + " : " + primero.getEdad());

        primero.setEdad(-5); // Intento invalido. El setter lo rechaza

        System.out.println("Tras setEdad(-5): " + primero.getEdad());

        primero.setEdad(4); // valido si cambia

        System.out.println("Tras setEdad(4): " + primero.getEdad());

    }
}
