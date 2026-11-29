/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 *
 * @author julia
 */
public class Connected implements Jogo {
    
    private int rodadaAtual;
    private int pontos = 0;
    private int tamanhoBandeja = 7;
    private ArrayList<Jogador> jogadores;
    private Set<String> dicionarioJogo;
    private List<Character> opcLetras;
    private Map<String, Jogador> donoPalavras;
    private Map<Character, Integer> valorLetras;
    private List<Character> saquinhoDeLetras;
 
    private static final Random random = new Random();
    
    
    public Connected(){
        jogadores = new ArrayList<>();
        donoPalavras = new HashMap<>();
        opcLetras = new ArrayList<>(); 
        saquinhoDeLetras = new ArrayList<>();
    }
    
    public ArrayList<Jogador> iniciarJogo(){
        System.out.println("Olá! Seja bem-vind@ ao Connected!");
        System.out.println("Vamos conferir as regras do jogo!");
        System.out.println("O Connected é um jogo 1v1 baseado em formar palavras com as letras disponíveis em sua bandeja");
        System.out.println("Vamos começar?");
        
        return jogadores;
}
    
    
    
     
    
}
