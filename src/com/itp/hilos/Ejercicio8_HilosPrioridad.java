package com.itp.hilos;

public class Ejercicio8_HilosPrioridad extends Thread {
    public void run() {
        System.out.println(getName() + " ejecutándose con prioridad " + getPriority());
    }

    public static void main(String[] args) {
        Ejercicio8_HilosPrioridad hilo1 = new Ejercicio8_HilosPrioridad();
        Ejercicio8_HilosPrioridad hilo2 = new Ejercicio8_HilosPrioridad();
        Ejercicio8_HilosPrioridad hilo3 = new Ejercicio8_HilosPrioridad();

        hilo1.setPriority(Thread.MIN_PRIORITY);
        hilo2.setPriority(Thread.NORM_PRIORITY);
        hilo3.setPriority(Thread.MAX_PRIORITY);

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}
