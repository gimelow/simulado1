/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.simulado1;

/**
 *
 * @author giovanna melo
 */
public class Simulado1 {

    public static void main(String[] args) {
        System.out.println("Hello World!");

        // //ex1
        // Carro c1 = new Carro();
        // // c1.mostrarEstado();
        // c1.alterarEstado();
        // c1.alterarEstado();
        // c1.acelerar(100);
        // // c1.mostrarEstado();

        // Carro c2 = new Carro();
        // c2.alterarEstado();
        // c2.alterarEstado();
        // c2.acelerar(110);

        // //ex2
        // Radar r1 = new Radar();
        // r1.inserir(c1);
        // r1.inserir(c2);
        // System.out.println("EM MOVIMENTO ---");
        // r1.carrosEmMovimento();
        // System.out.println("DESLIGADO ---");
        // r1.listarDesligados();

        //ex3
        Conta c1 = new Conta("giovanna", 110);
        Conta c2 = new Conta("beltrano", 0.1);
        System.out.println("saldo c1: " +c1.getSaldo());
        System.out.println("saldo c2: "+ c2.getSaldo());
        Transferencia t1 = new Transferencia();
        t1.transferir(c1, c2, 55);
        System.out.println("saldo c1: " +c1.getSaldo());
        System.out.println("saldo c2: "+ c2.getSaldo());





    }
}
