/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package connected;

import java.util.ArrayList;

/**
 *
 * @author julia
 */
public interface Jogo {
    ArrayList<Jogador> iniciarJogo();
    void jogarTurno(Jogador jogador);
    boolean jogoAcabou();
    void prepararRodada();
    void encerrarRodada();
    void pontuacao();
   // static int criarNumeroAleatorio(); foi criado na classe EventoSurpresa
}
