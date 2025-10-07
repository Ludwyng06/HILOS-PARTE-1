package com.itp.hilos;

public class Ejercicio11_Temporizador extends Thread {
    private int segundos;

    public Ejercicio11_Temporizador(int segundos) {
        this.segundos = segundos;
    }

    public void run() {
        System.out.println("Tarea iniciada por " + segundos + " segundos...");
        try {
            Thread.sleep(segundos * 1000L);
        } catch (InterruptedException e) {}
        System.out.println("Tarea finalizada.");
    }

    public static void main(String[] args) {
        new Ejercicio11_Temporizador(5).start();
    }
}
