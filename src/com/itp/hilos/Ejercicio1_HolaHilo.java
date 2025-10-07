package com.itp.hilos;

public class Ejercicio1_HolaHilo extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("El sistema está activo - " + getName());
        }
    }

    public static void main(String[] args) {
        Ejercicio1_HolaHilo hilo = new Ejercicio1_HolaHilo();
        hilo.start();
    }
}
