package com.itp.hilos;

class RegistroPaquete extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Registrando paquete");
        }
    }
}

class CalculoCosto extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Calculando costo");
        }
    }
}

public class Ejercicio2_DosTareas {
    public static void main(String[] args) {
        new RegistroPaquete().start();
        new CalculoCosto().start();
    }
}
