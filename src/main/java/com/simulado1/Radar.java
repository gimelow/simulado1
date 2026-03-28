package com.simulado1;

import java.util.ArrayList;

/**
 *
 * @author giovanna melo
 */
public class Radar {

    private ArrayList<Carro> carros;

    public Radar(){
        carros = new ArrayList<Carro>();
    }

    public void inserir(Carro carro){
        if(carro != null){
            carros.add(carro);
        }
    }

    public void carrosEmMovimento(){
        double somaVelocidade = 0;
        int qtd = 0;
        for(Carro carro : carros){
            if(carro.isMOVENDO()){
                somaVelocidade += carro.getVelocidade();
                qtd ++;
                carro.mostrarEstado(); 
            }
            double media = somaVelocidade / qtd;
            System.out.println("quantidade de carros em movimento: " +qtd);
            System.out.println("velocidade media: " +media);
        }
    }
    
        public void listarDesligados(){
            for(Carro carro : carros){
                if(carro.getEstado() == EstadoDoCarro.DESLIGADO){
                    carro.mostrarEstado();
                }
            }
        }
    
}
