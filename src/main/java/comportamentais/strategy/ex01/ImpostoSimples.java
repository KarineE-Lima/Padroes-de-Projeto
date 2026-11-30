package comportamentais.strategy.ex01;

public class ImpostoSimples implements ImpostoStrategy{
    @Override
    public double calcular(Pedido pedido) {
        return pedido.getValorProdutos() * 0.06;
    }
}
