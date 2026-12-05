/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author julia
 */
public class Connected implements Jogo {
    
    private int rodadaAtual;
    private int pontos = 0;
    private ArrayList<Jogador> jogadores;
    private Dicionario dicionarioJogo;
    private Map<String, Jogador> donoPalavras;
    private Map<Character, Integer> valorLetras;
    
    
    
    public Connected(){
        jogadores = new ArrayList<>();
        donoPalavras = new HashMap<>();
        Dicionario dicionarioJogo = new Dicionario();
    }
    
    public ArrayList<Jogador> iniciarJogo(){
        System.out.println("Olá! Seja bem-vind@ ao Connected!");
        System.out.println("Vamos conferir as regras do jogo!");
        System.out.println("O Connected é um jogo 1v1 baseado em formar palavras com as letras disponíveis em sua bandeja");
        System.out.println("Vamos começar?");
        
        try{
            dicionarioJogo.carregarPalavras();
        }catch(IOException e){
            System.out.println("Dicionário não pôde ser carregado, " + e.getMessage());
            System.exit(1);
        }
        
        return jogadores; //código beta (ainda preciso arrumar)
        
}
    
    
    
    
    
    
     
    
}
