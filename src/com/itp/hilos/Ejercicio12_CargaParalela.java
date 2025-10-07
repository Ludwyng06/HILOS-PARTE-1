package com.itp.hilos;

public class Ejercicio12_CargaParalela extends Thread {
    private String servidor;

    public Ejercicio12_CargaParalela(String servidor) {
        this.servidor = servidor;
    }

    public void run() {
        for (int i = 1; i <= 100; i += 20) {
            System.out.println(servidor + " cargando... " + i + "%");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {}
        }
        System.out.println(servidor + " carga completa ✅");
    }

    public static void main(String[] args) {
        new Ejercicio12_CargaParalela("Servidor 1").start();
        new Ejercicio12_CargaParalela("Servidor 2").start();
        new Ejercicio12_CargaParalela("Servidor 3").start();
    }
}
