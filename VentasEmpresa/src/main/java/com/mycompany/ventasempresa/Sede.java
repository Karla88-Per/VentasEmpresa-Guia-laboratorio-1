package com.mycompany.ventasempresa;


// Clase Sede - Representa una sede con ventas de lunes a domingo
public class Sede {

    private double[] ventas;

    public Sede() {
        ventas = new double[7];
        generarVentas(); // Genera ventas aleatorias al crear la sede
    }

     // Genera ventas aleatorias
    public void generarVentas() {
        for (int i = 0; i < ventas.length; i++) {
            ventas[i] = 100 + Math.random() * 900; // Ventas entre 100 y 1000
        }
    }


    // Devuelve el vector de ventas
    public double[] getVentas() {
        return ventas;
    }

    // Calcula promedio semanal
    public double calcularPromedio() {
        double suma = 0;
        for (double v : ventas) {
            suma += v;
        }
        return suma / ventas.length;
    }

    // Aumenta 15% ventas bajo la media
    public void aumentarVentasBajoMedia() {
        double promedio = calcularPromedio();
        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] < promedio) {
                ventas[i] *= 1.15; // Aumenta en un 15%
            }
        }
    }
}
