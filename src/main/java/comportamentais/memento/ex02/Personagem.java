package comportamentais.memento.ex02;

import java.util.ArrayList;
import java.util.List;

public class Personagem {
    private String nome;
    private int hp;
    private int nivel;
    private List<String> inventario;
    public String nomeCheckpoint;

    public Personagem(String nome, int hp, String armaInicial){
        this.nome = nome;
        this.hp = hp;
        this.nivel = 1;
        this.inventario = new ArrayList<>();
        inventario.add(armaInicial);
    }

    private static class PersonagemMemento implements SaveMemento{
        private final String nome;
        private final int hp;
        private final int nivel;
        private final List<String> inventario;
        private PersonagemMemento(String nome, int hp, int nivel, List<String> inventario){
            this.nome = nome;
            this.hp = hp;
            this.nivel = nivel;
            this.inventario = new ArrayList<>(inventario);
        }
    }

    public void receberDano(int dano){
        this.hp -= dano;
    }
    public void subirNivel(){
        this.nivel++;
    }
    public void coletarItem(String item){
        this.inventario.add(item);
    }
    public SaveMemento salvar(String nomeCheckpoint){
        this.nomeCheckpoint = nomeCheckpoint;
        return new PersonagemMemento(this.nome, this.hp, this.nivel, this.inventario);
    }
    public void carregar(SaveMemento save){
        PersonagemMemento personagem = (PersonagemMemento) save;
        this.nome = personagem.nome;
        this.nivel = personagem.nivel;
        this.hp = personagem.hp;
        this.inventario = new ArrayList<>(personagem.inventario);
    }

    public String getNomeCheckpoint(){
        return nomeCheckpoint;
    }

    @Override
    public String toString() {
        return "Personagem{" +
                "hp=" + hp +
                ", nome='" + nome + '\'' +
                ", nivel=" + nivel +
                ", inventario=" + inventario +
                '}';
    }
}
