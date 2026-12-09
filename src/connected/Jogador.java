/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;


/**
 *
 * @author julia
 */
public abstract class Jogador {
    
    protected String nomePersonagem;
    protected int idPersonagem;
    protected int idadePersonagem;
    protected String descPersonagem;
    protected List<Character> bandeja; //pq tem posição, a habilidade da July troca letras pela posição e a lista permite isso
    private static Set<Integer> personagemEscolhido = new HashSet<>();
    private SaquinhoLetras saquinho;
    private static final int TAMANHO_BANDEJA = 7;
    private int pontoIndividual = 0;
    private String nomeJogador;
    
    public Jogador(){
        this.bandeja = new ArrayList<>();
        this.saquinho = new SaquinhoLetras();
    }
    
    public Jogador(int idPersonagem, String nomePersonagem, int idadePersonagem, String descPersonagem){
        this(); //IA recomendou: chama o construtor sem parâmetros
        this.idPersonagem = idPersonagem;
        this.nomePersonagem = nomePersonagem;
        this.idadePersonagem = idadePersonagem;
        this.descPersonagem = descPersonagem;
    }
    
    public Jogador(String nomeJogador){
        this();
        this.nomeJogador = nomeJogador;
    }
    
    //Collection deixa o método mais seguro, para a lista não ser modificada
    public List<Character> getBandeja(){
        return Collections.unmodifiableList(bandeja); //O Connected pode ler a lista, mas não modificá-la
    }
    
    public String getNomePersonagem(){
        return nomePersonagem;
    }
    
    public int getPontos(){
        return pontoIndividual;
    }
    
    public String getNomeJogador(){
        return nomeJogador;
    }
    
    public boolean setPersonagem(int id){
        if(id < 1 || id > 3){
            System.out.println("Personagem inválido!");
            return false;
        }else if(personagemEscolhido.contains(id) ){
            System.out.println("Esse personagem já foi escolhido!");
            return false;
        }else{
            this.idPersonagem = id;
            personagemEscolhido.add(id);
            return true;
        }
    }
    
    //Pega as letras da classe que faz o sorteio e monta a bandeja do jogador
    public void montarBandeja(int tamanhoBandeja){
        bandeja.clear();
        List<Character> letrasSorteadas = saquinho.sortearLetra(tamanhoBandeja);
        bandeja.addAll(letrasSorteadas);
    }
    
    //Mostra para o jogador o personagem que ele escolheu
    //IA recomendou que o método fosse declarado na superclasse e apenas implementado nas subclasses
    //o que faz bastante sentido como ele faz a mesma coisa em todas as sub.
    //(um ponto de atenção para mim por não ter percebido antes)
    public void contarHistoria(){
        System.out.println("ID DO PERSONAGEM: " + idPersonagem );
        System.out.println("Olá! Eu sou " + nomePersonagem);
        System.out.println("Tenho " + idadePersonagem + " anos");
        System.out.println(descPersonagem);
     }
     
    //calcula os pontos do jogador na rodada
    public int calcularPontos(String palavra){
        List<Character> copiaBandeja = new ArrayList<>(bandeja);
        int pontosLocal = 0;
         
        for(int i = 0; i < palavra.length(); i++){
            Character letra = palavra.charAt(i);
            if(copiaBandeja.contains(letra)){
                if(letra == 'K' || letra == 'Y' || letra == 'Z' || letra == 'W'){
                    pontosLocal += 2;
                }else{
                    pontosLocal++;
                }
                copiaBandeja.remove(letra);
            }
        }
         
        return pontosLocal;
    }
     
    public void removerLetraUsada(String palavra){
        for(int i = 0; i < palavra.length(); i++){
            Character letra = palavra.charAt(i);
            //IA recomendou remover o if, mas com ele eu entendo melhor o método
            if(bandeja.contains(letra)){
                bandeja.remove(letra);
            }
        }   
    }
     
    public void somarPontos(int valor){
        pontoIndividual += valor;
    }
     
    public abstract void pensarEstrategia(Scanner teclado, EventoSurpresa evento); //método absrato
     
    public int aplicarEstrategia(String palavra, int multiplicador) {
       int pontos = calcularPontos(palavra) * multiplicador;
       somarPontos(pontos);
       removerLetraUsada(palavra);
       return pontos;
    }
     
     
     
   // MÉTODOS AUXILIARES QUE IRÃO SUSTENTAR A HABILIDADE DA JULY
     
    protected boolean substituirLetras(int... posicoes) { //varargs pq a July troca uma ou duas leras

    for (int i = 0; i < posicoes.length; i++) {

        if (posicoes[i] < 0 || posicoes[i] >= bandeja.size()) {
            return false;
        }

        for (int j = i + 1; j < posicoes.length; j++) {
            if (posicoes[i] == posicoes[j]) {
                return false;
            }
        }
    }

    // realiza um novo sorteio para as novas letras
    List<Character> novasLetras = saquinho.sortearLetra(posicoes.length);

    if (novasLetras.size() != posicoes.length) {
        return false;
    }

    // substitui as letras antigas pelas novas
    for (int i = 0; i < posicoes.length; i++) {
        bandeja.set(posicoes[i], novasLetras.get(i));
    }

    return true;
}
    
    
    
}
