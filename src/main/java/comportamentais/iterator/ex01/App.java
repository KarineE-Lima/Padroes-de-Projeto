package comportamentais.iterator.ex01;

public class App {
    public static void main(String[] args) {
        ListaCanais listaCanais = new ListaCanais();
        listaCanais.adicionarCanal("Rede Globo");
        listaCanais.adicionarCanal("SBT");
        listaCanais.adicionarCanal("Record");
        listaCanais.adicionarCanal("Bandeirantes");
        Iterator<String> iterator = listaCanais.criarIterator();
        while (iterator.temProximo()){
            System.out.println(iterator.proximo());
        }
    }
}
