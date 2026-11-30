package comportamentais.state.ex02;

public class App {
    public static void main(String[] args) {
        Documento documento1 = new Documento();
        System.out.println("Doc1");
        documento1.editarConteudo("Batata minha, é minha pq comprei!");
        documento1.avancarEtapa(false);
        documento1.avancarEtapa(true);
        System.out.println("Doc2");
        Documento documento2 = new Documento();
        documento2.editarConteudo("eu odeio padrões...");
        documento2.avancarEtapa(true);
    }
}
