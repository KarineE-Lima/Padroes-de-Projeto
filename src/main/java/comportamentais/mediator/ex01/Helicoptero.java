package comportamentais.mediator.ex01;

public class Helicoptero extends Aeronave{
    public Helicoptero(TorreMediator torre, String prefixo) {
        super(torre, prefixo);
    }

    @Override
    public void receberMensagem(String msg) {
        System.out.println("[HELICOPTERO " + prefixo + "] Mensagem da Torre: " + msg);
    }
}
