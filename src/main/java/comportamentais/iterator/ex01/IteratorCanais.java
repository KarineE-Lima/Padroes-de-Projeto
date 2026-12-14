package comportamentais.iterator.ex01;

import java.util.NoSuchElementException;

public class IteratorCanais implements Iterator<String>{

    private int posicao;
    private ListaCanais lista;
    public IteratorCanais(ListaCanais lista){
        this.posicao = 0;
        this.lista = lista;
    }
    @Override
    public boolean temProximo() {
        return posicao < lista.getQuantidade();
    }

    @Override
    public String proximo() {
        if(!temProximo()){
            throw new NoSuchElementException("Não há mais canais!");
        }
        return lista.getCanal(posicao++);
    }


}
