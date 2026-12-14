package comportamentais.iterator.ex02;

import java.util.Iterator;

public class App {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.adicionarMusica(new Musica("Sabrina Carpter", false,"Manchild"));
        playlist.adicionarMusica(new Musica("Rhianna", false, "Umbrella"));
        playlist.adicionarMusica(new Musica("Black Pink", true, "Kill this Love"));
        playlist.adicionarMusica(new Musica("Imagine Dragons", true, "Take me to the Beach"));
        System.out.println("Todas as músicas:");
        for (Musica m: playlist)
            System.out.println(m.toString());
        Iterator<Musica> favIt = playlist.iteratorFavoritas();
        System.out.println("As músicas favoritas:");
        while (favIt.hasNext()){
            System.out.println(favIt.next().toString());
        }

    }
}
