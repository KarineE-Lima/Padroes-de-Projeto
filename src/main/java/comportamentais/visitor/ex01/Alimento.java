package comportamentais.visitor.ex01;

public class Alimento implements ItemCarrinho{
    private String nome;
    private double preco;
    private boolean perecivel;

    public Alimento(String nome, boolean perecivel, double preco) {
        this.nome = nome;
        this.perecivel = perecivel;
        this.preco = preco;
    }

    @Override
    public void aceitar(ItemVisitor visitor) {
        visitor.visitarAlimento(this);
    }

    public String getNome() {
        return nome;
    }

    public boolean isPerecivel() {
        return perecivel;
    }

    public double getPreco() {
        return preco;
    }
}
