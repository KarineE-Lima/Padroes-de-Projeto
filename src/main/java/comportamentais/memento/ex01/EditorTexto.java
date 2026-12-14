package comportamentais.memento.ex01;

import java.time.LocalDate;

public class EditorTexto {
    private String conteudo;
    private int posicaoCursor;
    public EditorTexto(){
        this.conteudo = "";
        this.posicaoCursor = 0;
    }
    private static class TextoMemento implements Memento{
        private final String conteudo;
        private final int posicaoCursor;
        private final LocalDate dataCriacao;
        private TextoMemento(String conteudo, int posicaoCursor){
            this.conteudo = conteudo;
            this.posicaoCursor = posicaoCursor;
            this.dataCriacao = LocalDate.now();
        }
        @Override
        public String getDataCriacao() {
            return dataCriacao.toString();
        }
    }

    public void escrever(String texto){
        this.conteudo += texto;
        posicaoCursor = conteudo.length();
    }
    public Memento salvar(){
        return new TextoMemento(this.conteudo, this.posicaoCursor);
    }
    public void restaurar(Memento m){
        TextoMemento txt = (TextoMemento) m;
        this.conteudo = txt.conteudo;
        this.posicaoCursor = txt.posicaoCursor;
    }

    @Override
    public String toString() {
        return "EditorTexto{" +
                "conteudo='" + conteudo + '\'' +
                ", posicaoCursor=" + posicaoCursor +
                '}';
    }
}
