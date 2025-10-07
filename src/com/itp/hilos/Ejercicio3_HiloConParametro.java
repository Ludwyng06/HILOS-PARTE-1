package com.itp.hilos;

public class Ejercicio3_HiloConParametro extends Thread {
    private int transacciones;

    public Ejercicio3_HiloConParametro(int transacciones) {
        this.transacciones = transacciones;
    }

    public void run() {
        for (int i = 1; i <= transacciones; i++) {
            System.out.println("Procesando transacción " + i);
        }
    }

    public static void main(String[] args) {
        new Ejercicio3_HiloConParametro(5).start();
    }
}
