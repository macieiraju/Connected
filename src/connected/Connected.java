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
        Lia lia = new Lia();
        DomVocabulo dv = new DomVocabulo();
        July july = new July();
        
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
        
        System.out.println("================================");
        System.out.println("VAMOS CONHECER OS PERSONAGENS?");
        lia.contarHistoria();
        System.out.println("----------------");
        dv.contarHistoria();
        System.out.println("----------------");
        july.contarHistoria();
        System.out.println("================================");
        
        escolhaPersonagem(lia, dv, july);
        
        return jogadores; 
    }
    
    public void escolhaPersonagem(Lia lia, DomVocabulo dv, July july){
        for(int i = 1; i <= 2; i++){
           boolean escolhaValida = false;

            while (!escolhaValida) {

                System.out.println("Jogador " + i + ",");
                System.out.println("Qual dos personagens deseja escolher? Digite apenas seu ID!");
                System.out.println("Lembrando que: \n 1- Lia \n 2- Dom Vocábulo \n 3- July");

                if (!teclado.hasNextInt()) {
                    System.out.println("Digite um ID válido!");
                    teclado.nextLine();
                    continue;
                }

                int idJogador = teclado.nextInt();
                teclado.nextLine();

                Jogador personagemSelecionado = null;

                switch (idJogador) {
                    case 1:
                        personagemSelecionado = lia;
                        break;

                    case 2:
                        personagemSelecionado = dv;
                        break;

                    case 3:
                        personagemSelecionado = july;
                        break;

                    default:
                        System.out.println("Digite o número referente ao seu personagem (1, 2 ou 3)");
                        continue;
                }

                // valida se o personagem já foi escolhido
                if (personagemSelecionado.setPersonagem(idJogador)) {

                    jogadores.add(personagemSelecionado);
                    escolhaValida = true;

                    System.out.println("Personagem escolhido com sucesso!");
            } 
                
    }
        }
    }
    
    public void jogarTurno(Jogador jogador){
        limparTerminal();
        jogador.montarBandeja(7);
        System.out.println("Agora é a vez de: " + jogador.getNomePersonagem());
        System.out.println("Sua bandeja: " + jogador.getBandeja());
        oferecerHabilidade(jogador); //só roda caso seja a July
        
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
                 System.out.println("Restam " + (3 - tentativas) + " tentativas");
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
    
    public void jogarPartida(){
        rodadaAtual = 1;
        while(!jogoAcabou()){
            for(int i = 1; i <= 3; i++){
                limparTerminal();
                if(i != 4){
                    System.out.println("RODADA " + i);
                    for(Jogador j : jogadores ){
                        jogarTurno(j);
                        rodadaAtual++;
                    }
                }
            }  
        pontuacao();
            }
                
    }
    
    public boolean jogoAcabou(){
        if(rodadaAtual <= 3){
            return false;
        } 
        System.out.println("O jogo acabou!");
        return true;
    }
    
    public void pontuacao(){
        Jogador j1 = jogadores.get(0);
        Jogador j2 = jogadores.get(1);
        
        //Recomendação IA: criação de duas variáveis para armazenar os pontos de cada jogador
        int pontos1 = j1.getPontos();
        int pontos2 = j2.getPontos();
        
        if(pontos1 > pontos2){
                    System.out.println(j1.getNomePersonagem() + " venceu! \n Este foi o placar:");
                    System.out.println("Pontos de " + j1.getNomePersonagem()+":" + pontos1);
                    System.out.println("Pontos de " + j2.getNomePersonagem()+":" + pontos2);
                } else if(pontos2 > pontos1){
                    System.out.println(j2.getNomePersonagem() + " venceu!");
                    System.out.println("Pontos de " + j1.getNomePersonagem()+":" + pontos1);
                    System.out.println("Pontos de " + j2.getNomePersonagem()+":" + pontos2);
                }else{
                    System.out.println("Tivemos um empate técnico!");
                    System.out.println("Pontos de " + j1.getNomePersonagem()+":" + pontos1);
                    System.out.println("Pontos de " + j2.getNomePersonagem()+":" + pontos2);
                }
    }

    //MÉTODO JULY
    private void oferecerHabilidade(Jogador jogador) {

        if (jogador instanceof July && ((July) jogador).getHabilidadeDisponivel()) {

            System.out.println("\nJuly, deseja utilizar sua habilidade?");
            System.out.println("1 - Sim");
            System.out.println("2 - Não");

            int escolha = teclado.nextInt();
            teclado.nextLine();

            if (escolha == 1) {

                System.out.println("Quantas letras deseja trocar? (1 ou 2)");
                int quantidade = teclado.nextInt();
                teclado.nextLine();

                if (quantidade < 1 || quantidade > 2) {
                    System.out.println("Quantidade inválida!");
                    return;
                }

                int[] posicoes = new int[quantidade];

                for (int i = 0; i < quantidade; i++) {
                    System.out.println("Digite a posição da letra que deseja trocar:");
                    posicoes[i] = teclado.nextInt();
                    teclado.nextLine();
                }

                ((July) jogador).trocarLetras(posicoes);
            }
        }
    }   

    
    // LIMPAR TERMINAL
    
    public void limparTerminal(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    } 
}
