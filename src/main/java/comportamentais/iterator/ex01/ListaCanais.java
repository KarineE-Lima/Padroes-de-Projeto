package comportamentais.iterator.ex01;


public class ListaCanais implements ColecaoAgregada<String>{
    private String[] canais = new String[1000];
    private int quantidade;
    public ListaCanais(){
        this.quantidade = 0;
    }


    @Override
    public Iterator<String> criarIterator() {
        return new IteratorCanais(this);
    }
    public void adicionarCanal(String canal){
        canais[quantidade] = canal;
        quantidade++;
    }

    public String getCanal(int indice) {
        return canais[indice];
    }

    public int getQuantidade() {
        return quantidade;
    }
}
