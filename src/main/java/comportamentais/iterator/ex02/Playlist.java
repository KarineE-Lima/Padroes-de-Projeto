package comportamentais.iterator.ex02;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Playlist implements Iterable<Musica>{
    private List<Musica> musicas;
    public Playlist(){
        this.musicas =new ArrayList<>();
    }
    @Override
    public Iterator<Musica> iterator() {
        return musicas.iterator();
    }
    public void adicionarMusica(Musica m){
        musicas.add(m);
    }
    public Iterator<Musica> iteratorFavoritas(){
        return new IteratorFavoritas(this);
    }
    int getQuantidade(){
        return musicas.size();
    }
    Musica get(int posicao){
        return musicas.get(posicao);
    }

}
