package comportamentais.memento.ex02;

public class App {
    public static void main(String[] args) {
        Personagem personagem1 = new Personagem("José Bezerra", 100, "Espada de Madeira");
        GerenciadorSaves gerenciadorSaves = new GerenciadorSaves();
        gerenciadorSaves.salvarCheckPoint("Inicio", personagem1.salvar("Inicio"));
        personagem1.subirNivel();
        personagem1.coletarItem("Poção de Vida");
        gerenciadorSaves.salvarCheckPoint("Pre-Boss", personagem1.salvar("Pre-Boss"));
        personagem1.receberDano(90);
        personagem1.coletarItem("Escudo Quebrado");
        personagem1.carregar(gerenciadorSaves.obterCheckpoint("Pre-Boss"));
        System.out.println(personagem1.toString());
        personagem1.carregar(gerenciadorSaves.obterCheckpoint("Inicio"));
        System.out.println(personagem1.toString());
    }
}
