
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package connected;

import java.util.ArrayList;

/**
 *
 * @author julia
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Connected jogo = new Connected();

        ArrayList<Jogador> jogadores = jogo.iniciarJogo();

        // loop de turnos
        while (!jogo.jogoAcabou()) {
            jogo.prepararRodada();
            for (Jogador j : jogadores) {
                jogo.jogarTurno(j);
            }
            jogo.encerrarRodada();
        }

        jogo.pontuacao();
    }
    
}
