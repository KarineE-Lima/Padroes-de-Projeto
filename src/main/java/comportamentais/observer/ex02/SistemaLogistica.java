package comportamentais.observer.ex02;

public class SistemaLogistica implements AssinanteLoja{
    @Override
    public void receberNotificacao(TipoEvento evento, LojaVirtual loja) {
        System.out.println("Logística acionada para distribuir: " + loja.getProdutoEmEstoque());
    }
}
