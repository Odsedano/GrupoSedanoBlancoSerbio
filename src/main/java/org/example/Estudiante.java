package org.example;

class k {
}
public class Estudiante {
    private String nombre;
    private int edad;
    private String id;
    private double[] notas;

    // Constructor con nombre, edad y ID (notas vacías = 5 posiciones)
    public Estudiante(String nombre, int edad, String id) {
        this.nombre = nombre;
        this.edad = edad;
        this.id = id;
        this.notas = new double[5];
    }

    // Constructor con todos los atributos
    public Estudiante(String nombre, int edad, String id, double[] notas) {
        this.nombre = nombre;
        this.edad = edad;
        this.id = id;

        // Por seguridad: si pasan un array distinto de tamaño 5, se ajusta
        if (notas.length == 5) {
            this.notas = notas;
        } else {
            this.notas = new double[5];
            for (int i = 0; i < notas.length && i < 5; i++) {
                this.notas[i] = notas[i];
            }
        }
    }

    // Añadir una nota en una posición concreta
    public void agregarNota(int posicion, double nota) {
        if (posicion >= 0 && posicion < 5) {
            notas[posicion] = nota;
        } else {
            System.out.println("Posición fuera de rango (0-4).");
        }
    }

    // Promedio de notas
    public double calcularPromedio() {
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }

    // Nota máxima
    public double obtenerNotaMaxima() {
        double max = notas[0];
        for (double n : notas) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }

    // Nota mínima
    public double obtenerNotaMinima() {
        double min = notas[0];
        for (double n : notas) {
            if (n < min) {
                min = n;
            }
        }
        return min;
    }

    // ¿Aprobado?
    public boolean estaAprobado() {
        return calcularPromedio() >= 6.0;
    }

    // Mostrar boletín
    public void mostrarBoletin() {
        System.out.println("----- Boletín de " + nombre + " -----");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
        System.out.println("Promedio: " + calcularPromedio());
        System.out.println("Máxima: " + obtenerNotaMaxima());
        System.out.println("Mínima: " + obtenerNotaMinima());
        System.out.println("Estado: " + (estaAprobado() ? "Aprobado" : "Reprobado"));
        System.out.println("---------------------------------------");
        System.out.println();
    }
}
