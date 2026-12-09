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

/**
 *
 * @author julia
 */
public class SaquinhoLetras {
    
    private List<Character> listaLetras;
    private static final Map<Character, Integer> frequencia = new HashMap<>(); //map usado para frequencia de letras, para um sorteio mais equilibrado
    private Random random = new Random();
    
    public SaquinhoLetras(){
        frequencia.put('A', 14);
        frequencia.put('E', 11);
        frequencia.put('O', 10);
        frequencia.put('S', 8);
        frequencia.put('I', 7);
        frequencia.put('R', 6);
        frequencia.put('M', 5);
        frequencia.put('N', 5);
        frequencia.put('D', 5);
        frequencia.put('T', 5);
        frequencia.put('U', 4);
        frequencia.put('C', 4);
        frequencia.put('L', 3);
        frequencia.put('P', 3);
        frequencia.put('V', 2);
        frequencia.put('G', 1);
        frequencia.put('F', 1);
        frequencia.put('B', 1);
        frequencia.put('H', 1);
        frequencia.put('Q', 1);
        frequencia.put('J', 1);
        frequencia.put('Z', 1);
        frequencia.put('X', 1);
        frequencia.put('K', 1);
        frequencia.put('W', 1);
        frequencia.put('Y', 1); 
        
        listaLetras = new ArrayList<>();
        for (Map.Entry<Character, Integer> par : frequencia.entrySet()) {
        for (int i = 0; i < par.getValue(); i++) {
            listaLetras.add(par.getKey());
        }
    }
    }
    
     public List<Character> sortearLetra(int quantidade){
        
        List<Character> resultadoSorteio = new ArrayList<>();
        int total = Math.min(quantidade, listaLetras.size()); //serve para definir quantas voltas o for dá
        
        for(int i = 0; i < total ; i++){
             int indice = random.nextInt(listaLetras.size());
             Character letraSorteada = listaLetras.remove(indice);
             resultadoSorteio.add(letraSorteada);
             
        }
        
        return resultadoSorteio;
    }
    
     public int quantidadeRestante() {
     return listaLetras.size();
    }
    
    
    
}
