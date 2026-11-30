package comportamentais.strategy.ex01;

public class ImpostoImportacao implements ImpostoStrategy{
    @Override
    public double calcular(Pedido pedido) {
        return (pedido.getValorProdutos() + pedido.getValorFrete()) * 0.6;
    }
}
