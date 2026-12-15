package comportamentais.visitor.ex01;

public class Eletronico implements ItemCarrinho{
    private String nome;
    private double preco;
    private boolean importado;

    public Eletronico(boolean importado, String nome, double preco) {
        this.importado = importado;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public void aceitar(ItemVisitor visitor) {
        visitor.visitarEletronico(this);
    }

    public boolean isImportado() {
        return importado;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
