package comportamentais.iterator.ex02;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IteratorFavoritas implements Iterator<Musica> {
    private Playlist playlist;
    private int posicao;
    public IteratorFavoritas(Playlist playlist){
        this.playlist = playlist;
        this.posicao = 0;
        avancarParaProximaFavorita();
    }
    @Override
    public boolean hasNext() {
        return posicao < playlist.getQuantidade();
    }

    @Override
    public Musica next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Não há mais músicas favoritas!");
        }
        Musica musicaAtual = playlist.get(posicao);
        posicao++;
        avancarParaProximaFavorita();
        return musicaAtual;
    }

    private void avancarParaProximaFavorita(){
        while (hasNext() && !playlist.get(posicao).isFavorita())
            posicao++;
    }
}
