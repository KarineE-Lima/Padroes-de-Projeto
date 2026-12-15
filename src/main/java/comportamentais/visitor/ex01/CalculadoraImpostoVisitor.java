package comportamentais.visitor.ex01;

public class CalculadoraImpostoVisitor implements ItemVisitor{
    private double totalImposto;

    public CalculadoraImpostoVisitor() {
        this.totalImposto = 0.0;
    }

    @Override
    public void visitarLivro(Livro livro) {
        totalImposto += 0.0;
    }

    @Override
    public void visitarEletronico(Eletronico eletronico) {
        totalImposto += eletronico.getPreco() * (eletronico.isImportado() ? 0.25 : 0.15);
    }

    @Override
    public void visitarAlimento(Alimento alimento) {
        totalImposto += alimento.getPreco() * 0.05;
    }

    public double getTotalImposto() {
        return totalImposto;
    }
}
