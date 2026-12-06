/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

/**
 *
 * @author julia
 */
public class Lia extends Jogador {
    
    
    
    public Lia(){
        super(1, "Lia", 37, "Sou uma bibliotecária! Conheço até as palavras que todo mundo esquece!");
    }
    
    @Override
    public void montarBandeja(int tamanhoBandeja){
        super.montarBandeja(8);
    }
    
    @Override
    public void contarHistoria(){
         super.contarHistoria();
         System.out.println("No seu sorteio de letras, eu te presenteio com uma letra bônus!");
     }
    
}
