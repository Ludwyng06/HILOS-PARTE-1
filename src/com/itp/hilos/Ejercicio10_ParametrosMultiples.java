package com.itp.hilos;

public class Ejercicio10_ParametrosMultiples extends Thread {
    private int id;
    private double total;

    public Ejercicio10_ParametrosMultiples(int id, double total) {
        this.id = id;
        this.total = total;
    }

    public void run() {
        System.out.println("Pedido #" + id + " - Total: $" + total);
    }

    public static void main(String[] args) {
        new Ejercicio10_ParametrosMultiples(1, 45.5).start();
        new Ejercicio10_ParametrosMultiples(2, 89.9).start();
        new Ejercicio10_ParametrosMultiples(3, 120.0).start();
    }
}
