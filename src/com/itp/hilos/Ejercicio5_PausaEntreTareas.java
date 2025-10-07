package com.itp.hilos;

public class Ejercicio5_PausaEntreTareas extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Leyendo temperatura...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new Ejercicio5_PausaEntreTareas().start();
    }
}
