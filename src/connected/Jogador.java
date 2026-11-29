/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 *
 * @author julia
 */
public abstract class Jogador {
    
    private String nomePersonagem;
    private int idPersonagem;
    private int idadePersonagem;
    private String descPersonagem;
    private String habilidadePersonagem;
    private List<Character> bandeja;
    private static Set<Integer> personagemEscolhido = new HashSet<>();   
    
    public Jogador(String nomePersonagem,List<Character> bandeja){
        this.nomePersonagem = nomePersonagem;
        this.bandeja = bandeja;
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
    
    public List<Character> sorteioPalavras(int tamanhoBandeja){
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
    
    
    
    
    
}
