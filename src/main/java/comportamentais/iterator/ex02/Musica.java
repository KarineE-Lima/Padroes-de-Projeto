package comportamentais.iterator.ex02;

public class Musica {
    private String titulo;
    private String artista;
    private boolean favorita;

    public Musica(String artista, boolean favorita, String titulo) {
        this.artista = artista;
        this.favorita = favorita;
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public boolean isFavorita() {
        return favorita;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "artista='" + artista + '\'' +
                ", titulo='" + titulo + '\'' +
                ", favorita=" + favorita +
                '}';
    }
}
