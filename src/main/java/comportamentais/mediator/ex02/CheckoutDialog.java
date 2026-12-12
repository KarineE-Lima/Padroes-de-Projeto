package comportamentais.mediator.ex02;

public class CheckoutDialog implements CheckoutMediator{
    private BotaoConfirmarPedido botaoConfirmarPedido;
    private CampoTextoEndereco campoTextoEndereco;
    private CheckboxRetiradaLoja checkboxRetiradaLoja;

    public CheckoutDialog(){
        this.botaoConfirmarPedido = new BotaoConfirmarPedido(this);
        this.campoTextoEndereco = new CampoTextoEndereco(this);
        this.checkboxRetiradaLoja = new CheckboxRetiradaLoja(this);
    }

    @Override
    public void notificar(ComponenteUI remetente, String evento) {
        if (remetente == checkboxRetiradaLoja){
            System.out.println("Checkbox: " + evento);
            if (checkboxRetiradaLoja.isMarcado()){
                System.out.println("Retirada em loja");
                campoTextoEndereco.setHabilitado(false);
                botaoConfirmarPedido.setAtivo(true);
            } else {
                System.out.println("Entrega em casa");
                campoTextoEndereco.setHabilitado(true);
                botaoConfirmarPedido.setAtivo(!campoTextoEndereco.getTexto().trim().isEmpty());
            }
        }
        if (remetente == campoTextoEndereco){
            System.out.println("Campo Endereço: " + evento);
            if (!campoTextoEndereco.getTexto().trim().isEmpty()){
                botaoConfirmarPedido.setAtivo(true);
            }
        }
    }

    public BotaoConfirmarPedido getBotaoConfirmarPedido() {
        return botaoConfirmarPedido;
    }

    public CampoTextoEndereco getCampoTextoEndereco() {
        return campoTextoEndereco;
    }

    public CheckboxRetiradaLoja getCheckboxRetiradaLoja() {
        return checkboxRetiradaLoja;
    }
}
