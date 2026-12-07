

package com.mascotaspoo;

public class Pez extends ANIMAL {

    // Atributo propio
    private String tipoAgua;

    // Constructor
    public Pez(String nombre, int edad, double peso, String tipoAgua) {

        super(nombre, edad, peso);

        setTipoAgua(tipoAgua);
    }

    // Getter
    public String getTipoAgua() {
        return tipoAgua;
    }

    // Setter con validación
    public void setTipoAgua(String tipoAgua) {

        if (tipoAgua != null && (tipoAgua.equalsIgnoreCase("dulce") || tipoAgua.equalsIgnoreCase("salada"))) {

            this.tipoAgua = tipoAgua;

        } else {

            System.out.println(
                "Error: tipo de agua no válido. Se asigna 'dulce' por defecto.");

            this.tipoAgua = "dulce";
        }
    }

    // Implementación del método abstracto
    @Override
    public void hacerSonido() {

        System.out.println(
            getNombre() + " dice: ... (silencio bajo el agua)");
    }

    // Método exclusivo
    public void nadar() {

        System.out.println(
            getNombre() + " está nadando.");
    }

    // Método exclusivo
    public void soltarBurbujas(int cantidad) {

        for (int i = 1; i <= cantidad; i++) {

            System.out.println("🫧 Burbuja " + i);
        }
    }

    // Sobrescritura de dormir
    @Override
    public void dormir() {

        System.out.println(
            getNombre()
            + " descansa flotando sin cerrar los ojos...");
    }
}