/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

import java.util.Scanner;

/**
 *
 * @author julia
 */
public final class July extends Jogador {
    
    private boolean habilidadeUsada = false;
   
    
    public July (){
        super(3, "July", 24, "Sou uma jovem estudante e ã-mo pensar em estratégias");
    }
    
    public boolean getHabilidadeDisponivel(){
        return !habilidadeUsada;
    }
    //varargs pq a July troca uma ou duas leras
    public void trocarLetras(int... posicoes) {

        if (habilidadeUsada) {
            System.out.println("Habilidade já utilizada. Foi mal!");
            return;
        }

        if (posicoes.length < 1 || posicoes.length > 2) {
            System.out.println("Você só pode trocar uma ou duas letras!");
            return;
        }

        // converte as posições para índices da lista
        int[] indices = new int[posicoes.length];

        for (int i = 0; i < posicoes.length; i++) {
            indices[i] = posicoes[i] - 1;
        }

        if (substituirLetras(indices)) {
            habilidadeUsada = true;
            System.out.println("Letras trocadas com sucesso!");
            System.out.println("Nova bandeja: " + getBandeja());
        } else {
            System.out.println("Posições inválidas ou letras insuficientes no saquinho!");
        }
    }

    
    @Override
    public void contarHistoria(){
         super.contarHistoria();
         System.out.println("Eu te deixo trocar uma ou duas letras da bandeja na partida!");
    }
    
    @Override
    public void pensarEstrategia(Scanner teclado, EventoSurpresa evento) {
        if (habilidadeUsada) {
            return;
        }

        System.out.println("\nJuly, deseja utilizar sua habilidade?");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        
        if (lerInteiro(teclado, 1, 2) != 1) {
            return;   
        }

        System.out.println("Quantas letras deseja trocar? (1 ou 2)");
        int quantidade = lerInteiro(teclado, 1, 2);

        if (quantidade < 1 || quantidade > 2) {
            System.out.println("Quantidade inválida!");
            return;
        }

        int[] posicoes = new int[quantidade];
        for (int i = 0; i < quantidade; i++) {
            posicoes[i] = lerPosicao(teclado, evento, posicoes, i);
        }

        // não deixa trocar a letra obrigatória do evento
        if (evento != null && evento.getTipo() == EventoSurpresa.Tipo.LETRA_OBRIGATORIA) {
            char obrigatoria = evento.getLetra();

            for (int posicao : posicoes) {
                if (posicao >= 1
                        && posicao <= getBandeja().size()
                        && getBandeja().get(posicao - 1) == obrigatoria) {
                    System.out.println("Você não pode trocar a letra obrigatória do evento!");
                    return;
                }
            }
        }

        trocarLetras(posicoes);
    }
    
    private int lerPosicao(Scanner teclado, EventoSurpresa evento, int[] escolhidas, int quantasJaEscolhidas) {
        while (true) {
            System.out.println("Digite a posição da letra que deseja trocar (1 a " + getBandeja().size() + "):");
            int posicao = lerInteiro(teclado, 1, getBandeja().size());

            boolean repetida = false;
            for (int j = 0; j < quantasJaEscolhidas; j++) {
                if (escolhidas[j] == posicao) {
                    repetida = true;
                }
            }
            if (repetida) {
                System.out.println("Você já escolheu essa posição!");
                continue;
            }

            if (evento != null
                    && evento.getTipo() == EventoSurpresa.Tipo.LETRA_OBRIGATORIA
                    && getBandeja().get(posicao - 1) == evento.getLetra()) {
                System.out.println("Você não pode trocar a letra obrigatória do evento!");
                continue;
            }

            return posicao;
        }
    }
    
    private int lerInteiro(Scanner teclado, int min, int max) {
        while (true) {
            String linha = teclado.nextLine().trim();
            try {
                int valor = Integer.parseInt(linha);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Digite um número entre " + min + " e " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas um número!");
            }
        }
    }

}
