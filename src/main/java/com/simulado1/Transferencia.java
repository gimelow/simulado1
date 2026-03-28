package com.simulado1;

/**
 *
 * @author giovanna melo
 */
public class Transferencia {

    public void transferir(Conta de, Conta para, double valor){
        if(de.getSaldo() >= valor){
            de.retirar(valor);
            para.depositar(valor);
        }else{
            System.out.println("SALDO INSUFICIENTE PARA A TRANSFERENCIA...!");
        }
    }
}
