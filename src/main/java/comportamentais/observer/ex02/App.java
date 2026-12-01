package comportamentais.observer.ex02;

public class App {
    public static void main(String[] args) {
        LojaVirtual lojaVirtual = new LojaVirtual();
        ClienteCacadorDeOfertas cliente = new ClienteCacadorDeOfertas();
        SistemaLogistica sistemaLogistica = new SistemaLogistica();
        lojaVirtual.inscrever(TipoEvento.PROMOCAO, cliente);
        lojaVirtual.inscrever(TipoEvento.ESTOQUE_REPOSTO, sistemaLogistica);
        lojaVirtual.lancarPromocao("T-Shirt Insider Preta", 50);
        lojaVirtual.reporEstoque("Caneta Bic Rosa");
    }
}
