package comportamentais.observer.ex02;

public class ClienteCacadorDeOfertas implements AssinanteLoja{
    @Override
    public void receberNotificacao(TipoEvento evento, LojaVirtual loja) {
        System.out.println(loja.getUltimoProdutoPromocao() + " com " + loja.getPercentualDesconto() + "% de desconto!");
    }
}
