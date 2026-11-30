package comportamentais.strategy.ex01;

public class App {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(18, new FreteExpresso(), new ImpostoSimples(), 5, 148.22);
        System.out.println("Valor total do pedido: "+ pedido.calcularTotal());
        pedido.setFreteStrategy(new FreteGratis());
        System.out.println("Valor total do pedido: "+ pedido.calcularTotal());
    }
}
