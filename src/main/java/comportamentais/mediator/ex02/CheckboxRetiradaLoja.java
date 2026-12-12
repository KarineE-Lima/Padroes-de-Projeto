package comportamentais.mediator.ex02;

public class CheckboxRetiradaLoja extends ComponenteUI{
    private boolean marcado;
    public CheckboxRetiradaLoja(CheckoutMediator mediator) {
        super(mediator);
        this.marcado = false;
    }
    public void alternar(){
        this.marcado = !this.marcado;
        mediator.notificar(this, "ALTERNOU");
    }

    boolean isMarcado() {
        return marcado;
    }

    void setMarcado(boolean marcado) {
        this.marcado = marcado;
    }
}
