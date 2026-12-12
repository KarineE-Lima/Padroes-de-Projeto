package comportamentais.mediator.ex01;

public class AviaoComercial extends Aeronave{
    public AviaoComercial(TorreMediator torre, String prefixo) {
        super(torre, prefixo);
    }

    @Override
    public void receberMensagem(String msg) {
        System.out.println("[COMERCIAL " + prefixo + "] Mensagem da Torre: " + msg);
    }
}
