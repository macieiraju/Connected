/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.Normalizer;
import java.util.HashSet;
import java.util.Set;


/**
 *
 * @author julia
 */
public class Dicionario {
    private Set<String> palavras = new HashSet<>();
    
    public void carregarPalavras() throws IOException{
        try (BufferedReader br = new BufferedReader(new FileReader("palavras.txt"))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String palavraNormalizada = normalizarPalavra(linha);
                if (!palavraNormalizada.isEmpty()){
                     palavras.add(palavraNormalizada);
                }
               
            }
        
        }
    }
    
    
    public static String normalizarPalavra(String palavra){
        // converte as letras acentuadas nas respectivas letras sem acento (e converte para maiúsculas)
       String palavraNormalizada = Normalizer.normalize(palavra, Normalizer.Form.NFD);
        palavraNormalizada = palavraNormalizada.toUpperCase().trim();
        return palavraNormalizada.replaceAll("\\p{M}", "");
        
    }
    
    public boolean existePalavra(String palavra){
        if(palavra == null){
            return false;
        }
        String p = normalizarPalavra(palavra);
        return palavras.contains(p);
    }
    
}
