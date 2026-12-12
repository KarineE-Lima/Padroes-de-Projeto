package comportamentais.mediator.ex02;

public class BotaoConfirmarPedido extends ComponenteUI{
    private boolean ativo;
    public BotaoConfirmarPedido(CheckoutMediator mediator) {
        super(mediator);
        this.ativo = false;
    }
    public void clicar(){
        if (ativo)
            System.out.println("Pedido confirmado!");
        else
            System.out.println("Botão desabilitado!");
    }

    boolean isAtivo() {
        return ativo;
    }

    void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
