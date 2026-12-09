/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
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
    private ArrayList<Jogador> jogadores; //apresentação
    private Dicionario dicionarioJogo;
    private Map<String, Jogador> donoPalavras; //liga a palavra a quem a jogou. funciona para a regra de não poder usar palavras que já foram jogadas
    Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8);
    private EventoSurpresa eventoAtual;
    private static final int TOTAL_RODADAS = 3;
    private static final int TAMANHO_BANDEJA = 7;
    
    
    public Connected(){
        jogadores = new ArrayList<>();
        donoPalavras = new HashMap<>();
        dicionarioJogo = new Dicionario();
    }
    //método implementado
    @Override
    public ArrayList<Jogador> iniciarJogo(){
        rodadaAtual = 1;
        Lia lia = new Lia();
        DomVocabulo dv = new DomVocabulo();
        July july = new July();
        
        System.out.println("Olá! Seja bem-vind@ ao Connected!");
        System.out.println("Vamos conferir as regras do jogo!");
        System.out.println("================================");
        System.out.println("REGRAS DO CONNECTED");
        System.out.println("================================");
        System.out.println("O Connected é um jogo 1v1 de formar palavras.");
        System.out.println("O jogo tem " + TOTAL_RODADAS + " rodadas, e em cada uma os dois jogadores jogam um turno.");
        System.out.println();
        System.out.println("COMO FUNCIONA O TURNO:");
        System.out.println("- No começo de cada rodada, você recebe uma bandeja de letras sorteadas.");
        System.out.println("- Digite qualquer palavra que exista no dicionário.");
        System.out.println("- Você só ganha pontos pelas letras da palavra que estão na sua bandeja.");
        System.out.println("- Cada letra vale 1 ponto, e as letras K, Y, Z e W valem 2.");
        System.out.println("- A palavra precisa usar pelo menos uma letra da bandeja.");
        System.out.println("- Palavras já usadas na partida não podem ser repetidas.");
        System.out.println("- Você tem 3 tentativas por turno. Se quiser passar a vez, aperte ENTER sem digitar nada.");
        System.out.println();
        System.out.println("EVENTO SURPRESA:");
        System.out.println("- Na última rodada, um evento aleatório muda as regras:");
        System.out.println("  * Letra obrigatória: a palavra precisa conter uma letra sorteada.");
        System.out.println("  * Dobro de pontos: todas as palavras valem o dobro.");
        System.out.println("  * Palavra mínima: a palavra precisa ter pelo menos 5 letras.");
        System.out.println();
        System.out.println("VENCEDOR:");
        System.out.println("- Quem tiver mais pontos depois das " + TOTAL_RODADAS + " rodadas vence!");
        System.out.println("================================");
        System.out.println("Vamos começar?");
        
        aguardarEnter();
        //tratamento de exceção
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
    //método implementado
    //serve para deixar a chamada do aguardarEnter() em um só lugar, e não precisar repetir em cada saída
    @Override
    public void jogarTurno(Jogador jogador){
        executarTurno(jogador);   
        aguardarEnter();
    }
    
    public void executarTurno(Jogador jogador){
        limparTerminal();
        System.out.println("================================");
        System.out.println("RODADA " + rodadaAtual);
        System.out.println("================================");
        
        if (eventoAtual != null) {
            exibirEvento();
        }

        System.out.println("Agora é a vez de: " + jogador.getNomePersonagem());
        System.out.println("Sua bandeja: " + jogador.getBandeja());
        jogador.pensarEstrategia(teclado, eventoAtual);  
        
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
                 //IA tinha sugerido utilizar operador ternário, mas eu acho confuso
                 int multiplicador;
                 if (eventoAtual != null && eventoAtual.getTipo() == EventoSurpresa.Tipo.DOBRO_PONTOS){
                    multiplicador = 2;
                 } else {
                    multiplicador = 1;
                 }
                 
                 int pontos = jogador.aplicarEstrategia(palavra, multiplicador);
                 System.out.println("Pontos da palavra: " + pontos);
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
    
    // o que pode dar errado?
    public String validarPalavra(Jogador jogador, String palavraDigitada){
        //verificações
        if(!dicionarioJogo.existePalavra(palavraDigitada)){
            return "Palavra não existe!";
        }

        if (eventoAtual != null) {

            switch (eventoAtual.getTipo()) {

                case LETRA_OBRIGATORIA:
                    String palavraMaiuscula = palavraDigitada.toUpperCase();

                    if (!palavraMaiuscula.contains(
                        String.valueOf(eventoAtual.getLetra()))) {
                        return "Sua palavra precisa conter a letra " + eventoAtual.getLetra() + "!";
                    }
                    break;
                case PALAVRA_MINIMA:
                    if (palavraDigitada.length() < 5) {
                        return "A palavra precisa ter pelo menos 5 letras!";
                    }
                    break;
            }
        }
            
        int pontosRodada = jogador.calcularPontos(palavraDigitada);
        if(pontosRodada <= 0){
            return "Sua palavra precisa usar pelo menos uma letra da bandeja!";
        }
            
        if(donoPalavras.containsKey(palavraDigitada)){
            return "Palavra já utilizada!";
        }
            
         return null;   
      
    }
    //método implementado
    @Override
    public void prepararRodada() {
        eventoAtual = null;

        for (Jogador j : jogadores) {
            j.montarBandeja(TAMANHO_BANDEJA);
        }

        if (rodadaAtual == TOTAL_RODADAS) {
            eventoAtual = EventoSurpresa.sortear(jogadores.get(0).getBandeja(),jogadores.get(1).getBandeja());
        }
    }
    
    //método implementado
    @Override
    public void encerrarRodada() {
        rodadaAtual++;
    }
    
    private void aguardarEnter() {
        System.out.println("\nPressione ENTER para continuar...");
        teclado.nextLine();
    }
    
    private void exibirEvento() {

        System.out.println("\nEVENTO SURPRESA!");

        switch (eventoAtual.getTipo()) {

            case LETRA_OBRIGATORIA:
                System.out.println("Você precisa utilizar a letra " + eventoAtual.getLetra() + " na sua palavra!");
                break;
            case DOBRO_PONTOS:
                System.out.println("Agora TODAS as palavras valem o DOBRO de pontos!");
                break;
            case PALAVRA_MINIMA:
                System.out.println("Agora as palavras precisam ter PELO MENOS 5 letras!");
                break;
        }
    }
    
    //método implementado
    @Override
    public boolean jogoAcabou(){
        if(rodadaAtual <= TOTAL_RODADAS){
            return false;
        } 
        return true;
    }
    
    //método implementado
    @Override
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
        
        System.out.println("O jogo acabou!");
    }

    // LIMPAR TERMINAL
    
    public void limparTerminal(){
    System.out.print("\033[H\033[2J\033[3J");
    System.out.flush();
    }
}
