/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author julia
 */
public class Connected implements Jogo {
    
    private int rodadaAtual;
    private ArrayList<Jogador> jogadores;
    private Dicionario dicionarioJogo;
    private Map<String, Jogador> donoPalavras;
    private int idPersonagem;
    Scanner teclado = new Scanner(System.in);
    
    
    
    public Connected(){
        jogadores = new ArrayList<>();
        donoPalavras = new HashMap<>();
        dicionarioJogo = new Dicionario();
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
        
        for(int i = 1; i <= 2; i++){
            System.out.println("Jogador " + i + ",gostaríamos de saber seu nome! Pode nos dizer?");
            String novoJogador = teclado.nextLine();
            jogadores.add(new Jogador(novoJogador));
        }
        return jogadores;         
    }
    
    public void jogarTurno(Jogador jogador){
        jogador.montarBandeja();
        System.out.println("Agora é a vez de: " + jogador.getNomePersonagem());
        System.out.println("Sua bandeja: " + jogador.getBandeja());
        
        //recomendação IA: while com 3 tentativas, para não deixar um loop infinito de tentativas
        int tentativas = 0;
        
        
         while(tentativas < 3){
             System.out.println("Digite uma palavra:");
             String palavra = lerPalavra();
             if(palavra.isEmpty()){
                 System.out.println("Passou a vez!");
                 return;
             }
             String erro = validarPalavra(jogador, palavra);
             
             if(erro != null){
                 tentativas++;
                 System.out.println(erro);
                 System.out.println("Restam " + tentativas + " tentativas");
             }else{
                 int pontosRodada = jogador.calcularPontos(palavra);
                 System.out.println("Pontos da palavra: " + pontosRodada);
                 jogador.somarPontos(pontosRodada);
                 jogador.removerLetraUsada(palavra);
                 donoPalavras.put(palavra, jogador);

                 System.out.println("Sua pontuação: " + jogador.getPontos());
                 
                 return;
             }
         }
             System.out.println("Suas tentativas acabaram. Sinto muito!");
         
         
    }
    
    public String lerPalavra(){
        String palavraDigitada = teclado.nextLine();
        String palavraNormalizada = Dicionario.normalizarPalavra(palavraDigitada);
        return palavraNormalizada;
    }
    
    public String validarPalavra(Jogador jogador, String palavraDigitada){
        //verificações
        if(!dicionarioJogo.existePalavra(palavraDigitada)){
            return "Palavra não existe!";
        }
            
        int pontosRodada = jogador.calcularPontos(palavraDigitada);
        if(pontosRodada <= 0){
            return "Nenhuma letra da bandeja foi utilizada!";
            }
            
        if(donoPalavras.containsKey(palavraDigitada)){
            return "Palavra já utilizada!";
        }
            
         return null;   
      
    }
    
    public void pontuacao(){
        for(int i = 0; i < 3; i++){
            System.out.println("RODADA " + i);
            for(Jogador j : jogadores ){
                jogarTurno(j);
            }
        }
    }
 
} 
