package comportamentais.visitor.ex01;

import java.util.List;

public class App {
    public static void main(String[] args) {
        List<ItemCarrinho> itens = List.of(
                new Livro(0.353,15.9,"O Morro dos Ventos Uivantes"),
                new Eletronico(true, "Kindle 16gb", 899.0),
                new Alimento("Iogurte Batavo 800g", true, 12.45));
        CalculadoraFreteVisitor frete = new CalculadoraFreteVisitor();
        CalculadoraImpostoVisitor imposto = new CalculadoraImpostoVisitor();
        for(ItemCarrinho item: itens){
            item.aceitar(frete);
            item.aceitar(imposto);
        }
        System.out.println("Total frete: " + frete.getTotalFrete());
        System.out.println("Total imposto: " + imposto.getTotalImposto());
    }
}
