package com.itp.hilos;

class PrepararPlato extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Preparando plato");
    }
}

class AtenderPedido extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Atendiendo pedido");
    }
}

public class Ejercicio7_SimulacionConcurrente {
    public static void main(String[] args) {
        new PrepararPlato().start();
        new AtenderPedido().start();
    }
}
