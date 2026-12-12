package comportamentais.mediator.ex02.main;

import comportamentais.mediator.ex02.CheckoutDialog;

public class App {
    public static void main(String[] args) {
        CheckoutDialog checkout = new CheckoutDialog();
        checkout.getCheckboxRetiradaLoja().alternar();
        checkout.getBotaoConfirmarPedido().clicar();
    }
}
