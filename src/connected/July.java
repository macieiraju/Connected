/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connected;

/**
 *
 * @author julia
 */
public class July extends Jogador {
    
    private boolean habilidadeUsada = false;
   
    
    public July (){
        super(3, "July", 24, "Sou uma jovem estudante e ã-mo pensar em estratégias");
    }
    
    public boolean getHabilidadeDisponivel(){
        return !habilidadeUsada;
    }
    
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
    
}
