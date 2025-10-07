package com.itp.hilos;

public class Ejercicio4_HiloConNombre extends Thread {
    public Ejercicio4_HiloConNombre(String nombre) {
        setName(nombre);
    }

    public void run() {
        System.out.println("Conductor " + getName() + " en ruta");
    }

    public static void main(String[] args) {
        new Ejercicio4_HiloConNombre("Carlos").start();
        new Ejercicio4_HiloConNombre("Luisa").start();
        new Ejercicio4_HiloConNombre("Marta").start();
    }
}
