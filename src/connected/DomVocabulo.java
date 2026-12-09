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
public final class DomVocabulo extends Jogador {
    
    private static final int BONUS = 3;
    //private static final int BONUS = 10;

    private static final int TAMANHO_MINIMO = 6;
    
    
    public DomVocabulo (){
        super(2, "Dom Vocábulo", 59, "Sou um professor de Letras! Adoro palavras longas e elaboradas!");
    }
    
    // equivale ao modificaRegra() q foi pedido
    // a regra do Dom Vocábulo (+3 pontos em palavras de 6+ letras) é reescrita aqui
    @Override
    public int calcularPontos(String palavra){
       int pontosLocal = super.calcularPontos(palavra);
      
       if(pontosLocal == 0){
           pontosLocal = 0;
       }else if(palavra.length() >= TAMANHO_MINIMO){
           pontosLocal += BONUS;
       }
       
       return pontosLocal;
    }
    
    @Override
    public void contarHistoria(){
         super.contarHistoria();
         System.out.println("Comigo, palavras com " + TAMANHO_MINIMO + " letras ou mais ganham " + BONUS + " pontos bônus!");
    }
    
    @Override
    public void pensarEstrategia(Scanner teclado, EventoSurpresa evento) {
        System.out.println("Dica do Dom: palavras com " + TAMANHO_MINIMO + " letras ou mais ganham " + BONUS + " pontos!");
    }
}
