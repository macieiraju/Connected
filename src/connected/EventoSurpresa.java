/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 *
 * @author julia
 */
public class EventoSurpresa {
    
    public enum Tipo {
        LETRA_OBRIGATORIA,
        DOBRO_PONTOS,
        PALAVRA_MINIMA
    }
    
    private Tipo tipo;
    private char letra;
    
    public EventoSurpresa(Tipo tipo, char letra) {
        this.tipo = tipo;
        this.letra = letra;
    }
    
    public Tipo getTipo() {
        return tipo;
    }   

    public char getLetra() {
        return letra;
    }
    
    public static int criarNumeroAleatorio() {
        Random random = new Random();
        return random.nextInt(3) + 1;
    }
    
    
    public static EventoSurpresa sortear(
        List<Character> bandeja1,
        List<Character> bandeja2) {
        
        Set<Character> letrasComuns = new LinkedHashSet<>(bandeja1);
        letrasComuns.retainAll(new LinkedHashSet<>(bandeja2));
        List<Character> comuns = new ArrayList<>(letrasComuns);

        int numero;
        
        do {
        numero = criarNumeroAleatorio();

        }while (numero == 1 && comuns.isEmpty());

        switch (numero) {
            case 1:
                char letraSorteada = comuns.get(
                new Random().nextInt(comuns.size()));
            return new EventoSurpresa(
                Tipo.LETRA_OBRIGATORIA, letraSorteada);
               

            case 2:
                return new EventoSurpresa(Tipo.DOBRO_PONTOS, '\0');
                
            case 3:
                return new EventoSurpresa(Tipo.PALAVRA_MINIMA, '\0');
                
            default:
                throw new IllegalStateException("Evento inválido!");
        }
    }    
 
}
