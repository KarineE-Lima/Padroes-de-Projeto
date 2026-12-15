package comportamentais.visitor.ex01;

public class CalculadoraFreteVisitor implements ItemVisitor{
    private double totalFrete;
    public CalculadoraFreteVisitor(){
        this.totalFrete = 0;
    }
    @Override
    public void visitarLivro(Livro livro) {
        totalFrete += livro.getPeso() * 5.0;
    }

    @Override
    public void visitarEletronico(Eletronico eletronico) {
        totalFrete += eletronico.isImportado() ? 50.0 : 25.0;
    }

    @Override
    public void visitarAlimento(Alimento alimento) {
        totalFrete += alimento.isPerecivel() ? 15.0 : 8.0;
    }

    public double getTotalFrete() {
        return totalFrete;
    }
}
