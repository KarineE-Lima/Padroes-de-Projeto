package comportamentais.mediator.ex02;

public class CampoTextoEndereco extends ComponenteUI{
    private String texto;
    private boolean habilitado;
    public CampoTextoEndereco(CheckoutMediator mediator) {
        super(mediator);
        this.habilitado = true;
        this.texto = "";
    }
    public void digitar(String texto){
        if (!habilitado) return;
        this.texto = texto;
        mediator.notificar(this, "DIGITOU");
    }

    boolean isHabilitado() {
        return habilitado;
    }

    void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    String getTexto() {
        return texto;
    }

    void setTexto(String texto) {
        this.texto = texto;
    }
}
