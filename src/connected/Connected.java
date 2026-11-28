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
    private int pontos;
    private int tamanhoBandeja = 7;
    private ArrayList<Jogador> jogadores;
    private Set<String> dicionarioJogo;
    private List<Character> opcLetras;
    private Map<String, Jogador> donoPalavras;
    private Map<Character, Integer> valorLetras;
    private static final String Alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random random = new Random();
    private List<Character> bandeja;
    
    
    public Connected(){
        jogadores = new ArrayList<>();
        donoPalavras = new HashMap<>();
        opcLetras = new ArrayList<>(); 
        bandeja = new ArrayList<>();
    }
    
    public ArrayList<Jogador> iniciarJogo(){
        System.out.println("Olá! Seja bem-vind@ ao Connected!");
        System.out.println("Vamos conferir as regras do jogo!");
        System.out.println("O Connected é um jogo 1v1 baseado em formar palavras com as letras disponíveis em sua bandeja");
        System.out.println("Vamos começar?");
        
        return jogadores;
}
    
    public List<Character> sorteioPalavras(int tamanhoBandeja){
        for(int i = 0; i < tamanhoBandeja; i++){
           bandeja.add(Alfabeto.charAt(random.nextInt(Alfabeto.length())));
        }
        return bandeja;
    }
    
    public boolean verificaLetras(String palavra){
        List<Character> copiaBandeja = new ArrayList<>(bandeja);
        palavra = palavra.toUpperCase();
        for(int i = 0; i < palavra.length(); i++){
           Character letra = palavra.charAt(i);
           if(!copiaBandeja.contains(letra)){
               return false;
           }else{
               copiaBandeja.remove(letra);
           }
        }
            
            return true;
    }
    
}
