/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.HashSet;
import java.util.Set;


/**
 *
 * @author julia
 */
public class Dicionario {
    //TIVE Q ALTERAR O CÓDIGO PÓS VÍDEO PARA QUE RODASSE O ARQUIVO TXT EM OUTRAS IDE
    
    private static final String ARQUIVO = "dicionario_PT-BR.txt";
    
    private Set<String> palavras = new HashSet<>(); //aqui "só" verificamos se a palavra existe, ent o Set funciona bem
    //pq não um List? pq numa List, o contains percorreria a lista inteira a cada tentativa, o Set só responde se tem ou não, descartando possíveis palavras duplicadas
    
    public void carregarPalavras() throws IOException {
        InputStream entrada = Dicionario.class.getResourceAsStream("/" + ARQUIVO);
        
        if (entrada == null) {
            File arquivo = new File(ARQUIVO);
            if (!arquivo.exists()) {
                throw new FileNotFoundException(
                    ARQUIVO + " não encontrado. Coloque-o na mesma pasta do jogo.");
            }
            entrada = new FileInputStream(arquivo);
        }
        //BufferedReader para ler o texto linha por linha
        //FileInputStream para abrir o arquivo
        //InputStreamReader para traduzir para texto
        try (BufferedReader br = new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String palavraNormalizada = normalizarPalavra(linha);
                if (!palavraNormalizada.isEmpty()) {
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
