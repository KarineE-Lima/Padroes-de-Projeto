package comportamentais.visitor.ex01;

public class Livro implements ItemCarrinho{
    private String titulo;
    private double preco;
    private double peso;

    public Livro(double peso, double preco, String titulo) {
        this.peso = peso;
        this.preco = preco;
        this.titulo = titulo;
    }

    @Override
    public void aceitar(ItemVisitor visitor) {
        visitor.visitarLivro(this);
    }

    public double getPeso() {
        return peso;
    }

    public double getPreco() {
        return preco;
    }

    public String getTitulo() {
        return titulo;
    }
}
