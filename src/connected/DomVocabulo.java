/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

/**
 *
 * @author julia
 */
public class DomVocabulo extends Jogador {
    
    
    public DomVocabulo (){
        super(2, "Dom Vocábulo", 59, "Sou um professor de Letras! Adoro palavras longas e elaboradas!");
    }
    
    @Override
    public int calcularPontos(String palavra){
       int pontosLocal = super.calcularPontos(palavra);
      
       if(pontosLocal == 0){
           pontosLocal = 0;
       }else if(palavra.length() >= 6){
           pontosLocal += 3;
       }
       
       return pontosLocal;
    }
    
    @Override
    public void contarHistoria(){
         super.contarHistoria();
         System.out.println("Comigo, palavras com 6 letras ou mais ganham +3 pontos bônus!");
     }
}
