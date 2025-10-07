package com.itp.hilos;

public class Ejercicio9_CicloVida extends Thread {
    public void run() {
        System.out.println("Estado en ejecución: " + getState());
    }

    public static void main(String[] args) throws InterruptedException {
        Ejercicio9_CicloVida hilo = new Ejercicio9_CicloVida();
        System.out.println("Estado inicial: " + hilo.getState());
        hilo.start();
        Thread.sleep(100);
        System.out.println("Estado después de iniciar: " + hilo.getState());
    }
}
