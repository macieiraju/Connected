/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.util.Scanner;

/**
 *
 * @author julia
 */
public final class Lia extends Jogador {
 //final pq a classe não foi feita para ser extendida, todos os personagens são completos   
    
    
    public Lia(){
        super(1, "Lia", 37, "Sou uma bibliotecária! Conheço até as palavras que todo mundo esquece!");
    }
    
    // equivale ao modificaRegra() q foi pedido
    // Lia começa o jogo com uma bandeja de 8 letras ao invés de 7
    @Override
    public void montarBandeja(int tamanhoBandeja){
        super.montarBandeja(tamanhoBandeja + 1);
    }
    
    @Override
    public void contarHistoria(){
         super.contarHistoria();
         System.out.println("No seu sorteio de letras, eu te presenteio com uma letra bônus!");
    }
    
    @Override
    public void pensarEstrategia(Scanner teclado, EventoSurpresa evento) {
        System.out.println("Dica da Lia: você tem 8 letras, aproveite a extra!");
    }
    
}
