
package com.simulado1;

/**
 *
 * @author giovanna melo
 */
public class Carro {
    private EstadoDoCarro estado;
    private double velocidade;

    public Carro(){
        estado = EstadoDoCarro.DESLIGADO;
        velocidade = 0;
    }

    public EstadoDoCarro getEstado() {
        return estado;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void alterarEstado(){
        switch(estado){
            case DESLIGADO -> estado = EstadoDoCarro.LIGADO;
            case LIGADO -> estado = EstadoDoCarro.MOVENDO;
            case MOVENDO -> {
                estado = EstadoDoCarro.DESLIGADO;
                velocidade = 0;
            }
            case PARADO -> estado = EstadoDoCarro.DESLIGADO;
        }
    }

    public void acelerar(double incremento){
        if(estado == EstadoDoCarro.MOVENDO){
            velocidade += incremento;
        }
    }

    public void mostrarEstado(){
        System.out.println("velocidade: "+getVelocidade());
        System.out.println("estado do carro: "+getEstado());
    }


    public boolean isMOVENDO(){
         return estado == EstadoDoCarro.MOVENDO;
    }


}
